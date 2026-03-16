package com.manufacture.ops.modules.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.security.SecurityUtils;
import com.manufacture.ops.modules.asset.entity.AssetDevice;
import com.manufacture.ops.modules.asset.entity.AssetDeviceCategory;
import com.manufacture.ops.modules.asset.entity.AssetDeviceFile;
import com.manufacture.ops.modules.asset.entity.AssetDeviceStatusLog;
import com.manufacture.ops.modules.asset.mapper.AssetDeviceCategoryMapper;
import com.manufacture.ops.modules.asset.mapper.AssetDeviceFileMapper;
import com.manufacture.ops.modules.asset.mapper.AssetDeviceMapper;
import com.manufacture.ops.modules.asset.mapper.AssetDeviceStatusLogMapper;
import com.manufacture.ops.modules.asset.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetServiceImpl implements AssetService {

    private final AssetDeviceCategoryMapper categoryMapper;
    private final AssetDeviceMapper deviceMapper;
    private final AssetDeviceFileMapper fileMapper;
    private final AssetDeviceStatusLogMapper statusLogMapper;

    @Override
    public List<AssetDeviceCategory> listCategories() {
        return categoryMapper.selectList(new LambdaQueryWrapper<AssetDeviceCategory>().eq(AssetDeviceCategory::getStatus, 1).orderByAsc(AssetDeviceCategory::getSort));
    }

    @Override
    public Page<AssetDevice> pageDevices(long current, long size, String keyword, Long categoryId, String status) {
        LambdaQueryWrapper<AssetDevice> wrapper = new LambdaQueryWrapper<AssetDevice>()
                .eq(AssetDevice::getDeleted, 0)
                .and(StringUtils.isNotBlank(keyword), w -> w.like(AssetDevice::getAssetNo, keyword).or().like(AssetDevice::getDeviceName, keyword))
                .eq(categoryId != null, AssetDevice::getCategoryId, categoryId)
                .eq(StringUtils.isNotBlank(status), AssetDevice::getStatus, status)
                .orderByDesc(AssetDevice::getId);
        Page<AssetDevice> page = new Page<>(current, size);
        deviceMapper.selectPage(page, wrapper);
        return page;
    }

    @Override
    public AssetDevice getDeviceDetail(Long id) {
        return deviceMapper.selectById(id);
    }

    @Override
    public List<AssetDeviceFile> listFiles(Long deviceId) {
        return fileMapper.selectList(new LambdaQueryWrapper<AssetDeviceFile>().eq(AssetDeviceFile::getDeviceId, deviceId));
    }

    @Override
    public List<AssetDeviceStatusLog> listStatusLogs(Long deviceId) {
        return statusLogMapper.selectList(new LambdaQueryWrapper<AssetDeviceStatusLog>().eq(AssetDeviceStatusLog::getDeviceId, deviceId).orderByDesc(AssetDeviceStatusLog::getOccurTime));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveDevice(AssetDevice device) {
        device.setDeleted(0);
        deviceMapper.insert(device);
        insertStatusLog(device.getId(), null, device.getStatus(), "设备建档");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDevice(AssetDevice device) {
        AssetDevice dbDevice = deviceMapper.selectById(device.getId());
        deviceMapper.updateById(device);
        if (dbDevice != null && !StringUtils.equals(dbDevice.getStatus(), device.getStatus())) {
            insertStatusLog(device.getId(), dbDevice.getStatus(), device.getStatus(), "状态变更");
        }
    }

    private void insertStatusLog(Long deviceId, String fromStatus, String toStatus, String reason) {
        AssetDeviceStatusLog log = new AssetDeviceStatusLog();
        log.setDeviceId(deviceId);
        log.setFromStatus(fromStatus);
        log.setToStatus(toStatus);
        log.setReason(reason);
        log.setOperator(SecurityUtils.getCurrentUsername("system"));
        log.setOccurTime(LocalDateTime.now());
        statusLogMapper.insert(log);
    }
}
