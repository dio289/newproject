package com.manufacture.ops.modules.file.controller;

import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.modules.asset.entity.AssetDeviceFile;
import com.manufacture.ops.modules.asset.mapper.AssetDeviceFileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    @Value("${app.file.upload-path:uploads}")
    private String uploadPath;

    private final AssetDeviceFileMapper assetDeviceFileMapper;

    @PostMapping("/upload")
    public ApiResponse<Map<String, Object>> upload(@RequestParam("file") MultipartFile file,
                                                   @RequestParam(required = false) Long deviceId) throws IOException {
        String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
        String filename = UUID.randomUUID() + (extension == null ? "" : "." + extension);
        Path targetDir = Paths.get(uploadPath, LocalDate.now().toString());
        Files.createDirectories(targetDir);
        Path targetFile = targetDir.resolve(filename);
        file.transferTo(targetFile);
        String url = "/uploads/" + LocalDate.now() + "/" + filename;
        if (deviceId != null) {
            AssetDeviceFile assetFile = new AssetDeviceFile();
            assetFile.setDeviceId(deviceId);
            assetFile.setFileName(file.getOriginalFilename());
            assetFile.setFileUrl(url);
            assetFile.setFileType(file.getContentType());
            assetFile.setFileSize(file.getSize());
            assetDeviceFileMapper.insert(assetFile);
        }
        return ApiResponse.success(Map.of("fileName", file.getOriginalFilename(), "url", url));
    }
}
