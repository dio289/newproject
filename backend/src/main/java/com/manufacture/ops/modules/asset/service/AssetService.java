package com.manufacture.ops.modules.asset.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.modules.asset.entity.AssetDevice;
import com.manufacture.ops.modules.asset.entity.AssetDeviceCategory;
import com.manufacture.ops.modules.asset.entity.AssetDeviceFile;
import com.manufacture.ops.modules.asset.entity.AssetDeviceStatusLog;

import java.util.List;

public interface AssetService {
    List<AssetDeviceCategory> listCategories();

    Page<AssetDevice> pageDevices(long current, long size, String keyword, Long categoryId, String status);

    AssetDevice getDeviceDetail(Long id);

    List<AssetDeviceFile> listFiles(Long deviceId);

    List<AssetDeviceStatusLog> listStatusLogs(Long deviceId);

    void saveDevice(AssetDevice device);

    void updateDevice(AssetDevice device);
}
