package com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation;

import com.pro.Dukaan.Springbootmajor1.Exception.BadRequestException;
import com.pro.Dukaan.Springbootmajor1.Service.FileService;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImple implements FileService {
    @Override
    public String uploadImage(MultipartFile multipartFile, String path) throws IOException {
        String filename = multipartFile.getOriginalFilename();
        String UUID = java.util.UUID.randomUUID().toString();
        String extension = filename.substring(filename.lastIndexOf("."));
        String newFileName = UUID+extension;
        String newFileNameWithPath = path+newFileName;

        if (extension.equalsIgnoreCase(".jpg") || extension.equalsIgnoreCase(".jpeg") || extension.equalsIgnoreCase(".pdf")) {
            File folder = new File(path);
            if (!folder.exists()) {
                folder.mkdirs();
            }
        }
        else{
            throw  new BadRequestException("BadRequestException");
        }
        Files.copy(multipartFile.getInputStream(), Paths.get(newFileNameWithPath));

        return  newFileName;
    }

    @Override
    public InputStream get(String name, String path) throws FileNotFoundException {
        String fileNameWithPath = path+File.separator+name;
        InputStream inputStream =  new FileInputStream(fileNameWithPath);
        return inputStream;
    }
}
