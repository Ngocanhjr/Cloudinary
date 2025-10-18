package com.rhna.Cloudinary.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

//Mục đích nhận lại url từ multipartFile
public interface FileUpload {
    String uploadFile (MultipartFile multipartFile) throws IOException;
}
