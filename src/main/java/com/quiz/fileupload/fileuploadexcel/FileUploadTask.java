package com.quiz.fileupload.fileuploadexcel;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
public class FileUploadTask {

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("/file")MultipartFile file)throws IOException{
        System.out.println("file name :"+file.getOriginalFilename());
        return  "file upload successfully";
    }
}
