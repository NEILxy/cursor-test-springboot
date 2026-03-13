package com.neil.cursortestspringboot.controller;

import com.neil.cursortestspringboot.service.OfficeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@RestController
@RequestMapping("/api/office")
public class OfficeController {

    @Autowired
    private OfficeService officeService;

    private static final String INPUT_DIR = "D:/office-temp/input/";
    private static final String OUTPUT_DIR = "D:/office-temp/output/";

    @PostMapping("/convertToPdf")
    public ResponseEntity<String> convertToPdf(@RequestParam("file") MultipartFile file) {

        try {
            // ===== 1. 确保目录存在 =====
            new File(INPUT_DIR).mkdirs();
            new File(OUTPUT_DIR).mkdirs();

            // ===== 2. 生成唯一文件名 =====
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String uuid = UUID.randomUUID().toString().replace("-", "");

            String inputPath = INPUT_DIR + uuid + suffix;
            String outputPath = OUTPUT_DIR + uuid + ".pdf";

            // ===== 3. 保存上传文件 =====
            File inputFile = new File(inputPath);
            file.transferTo(inputFile);

            // ===== 4. 转换 =====
            officeService.convertToPdf(inputPath, outputPath);

            // ===== 5. 返回 PDF 路径 =====
            return ResponseEntity.ok(outputPath);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("转换失败：" + e.getMessage());
        }
    }

}
