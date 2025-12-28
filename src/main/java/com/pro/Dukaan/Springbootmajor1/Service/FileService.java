package com.pro.Dukaan.Springbootmajor1.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;


public interface FileService {

    public  String uploadImage(MultipartFile multipartFile, String path) throws IOException;
    public InputStream get(String name,String path) throws FileNotFoundException;
}
