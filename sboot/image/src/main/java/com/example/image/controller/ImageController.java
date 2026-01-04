package com.example.image.controller;

import com.example.image.model.Image;
import com.example.image.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
   
@RestController
public class ImageController {

    @Autowired
    private ImageService imageService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestPart Image image,
    		@RequestParam("image") MultipartFile file) throws IOException {
        return imageService.saveImage(image, file);
    }
     
    @GetMapping("/image")
    public List<Image> getImage(){
    	return imageService.getImage();
    }
}