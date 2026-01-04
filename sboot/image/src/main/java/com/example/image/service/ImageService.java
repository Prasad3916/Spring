package com.example.image.service;
import com.example.image.model.Image;
import com.example.image.repository.ImageRepository;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public class ImageService {
	@Autowired
	private ImageRepository repo;
    public ResponseEntity<String> saveImage(Image image,
    		MultipartFile file) throws IOException {
        image.setImageName(file.getOriginalFilename());
        image.setImageType(file.getContentType());
        image.setImageData(file.getBytes());
        repo.save(image); // You'll need to implement this in your service
        return ResponseEntity.ok("Image uploaded successfully");
    }
    public List<Image> getImage() {
    	return repo.findAll();
    }
}
