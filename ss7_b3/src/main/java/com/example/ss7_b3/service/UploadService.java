package com.example.ss7_b3.service;


import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class UploadService {
    @Autowired
    private ServletContext servletContext;

    public String uploadFile(MultipartFile file) {
        String fileName = file.getOriginalFilename();
        // Lấy đường dẫn thật đến thư mục /uploads trong webapp
        String uploadDir = servletContext.getRealPath("/uploads/");
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File dest = new File(dir, fileName);
        try {
            file.transferTo(dest);
            // Trả về URL public
            return "/uploads/" + fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
