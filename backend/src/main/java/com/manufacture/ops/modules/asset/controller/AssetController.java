package com.manufacture.ops.modules.asset.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.asset.entity.AssetDevice;
import com.manufacture.ops.modules.asset.entity.AssetDeviceCategory;
import com.manufacture.ops.modules.asset.entity.AssetDeviceFile;
import com.manufacture.ops.modules.asset.entity.AssetDeviceStatusLog;
import com.manufacture.ops.modules.asset.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asset")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService assetService;

    @GetMapping("/categories")
    public ApiResponse<List<AssetDeviceCategory>> categories() {
        return ApiResponse.success(assetService.listCategories());
    }

    @GetMapping("/devices")
    public ApiResponse<PageResponse<AssetDevice>> devices(@RequestParam(defaultValue = "1") long current,
                                                          @RequestParam(defaultValue = "10") long size,
                                                          @RequestParam(required = false) String keyword,
                                                          @RequestParam(required = false) Long categoryId,
                                                          @RequestParam(required = false) String status) {
        Page<AssetDevice> page = assetService.pageDevices(current, size, keyword, categoryId, status);
        return ApiResponse.success(PageResponse.<AssetDevice>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/devices/{id}")
    public ApiResponse<Map<String, Object>> detail(@PathVariable Long id) {
        AssetDevice device = assetService.getDeviceDetail(id);
        List<AssetDeviceFile> files = assetService.listFiles(id);
        List<AssetDeviceStatusLog> logs = assetService.listStatusLogs(id);
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("device", device);
        map.put("files", files);
        map.put("statusLogs", logs);
        return ApiResponse.success(map);
    }

    @PostMapping("/devices")
    @OperationLog(module = "设备台账", type = "新增")
    public ApiResponse<Void> save(@RequestBody AssetDevice device) {
        assetService.saveDevice(device);
        return ApiResponse.success("保存成功", null);
    }

    @PutMapping("/devices/{id}")
    @OperationLog(module = "设备台账", type = "编辑")
    public ApiResponse<Void> update(@PathVariable Long id, @RequestBody AssetDevice device) {
        device.setId(id);
        assetService.updateDevice(device);
        return ApiResponse.success("更新成功", null);
    }
}
