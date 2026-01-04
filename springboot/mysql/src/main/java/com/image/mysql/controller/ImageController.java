package com.image.mysql.controller;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.image.mysql.model.Image;
import com.image.mysql.service.ImageService;

@RestController
public class ImageController {
 
	@Autowired
	ImageService is;
	 
	@PostMapping("/addimage")
	@CrossOrigin
	public ResponseEntity<Image> addImage(@RequestPart Image data,@RequestPart MultipartFile image) throws IOException{
		
		return is.addImage(data, image);
	}
	
	@GetMapping("/image/{id}")
	public Image getImageById(@PathVariable int id) {
		return is.getImageById(id);
	}
	 
	@GetMapping("/{id}")
	@CrossOrigin
	public ResponseEntity<byte[]> getImage(@PathVariable int id){
//		Image image=is.getImageById(id);
//		byte[] imageFile=image.getImageFile();
//		return ResponseEntity.ok()
//				.contentType(MediaType.valueOf(image.getImageType()))
//				.body(imageFile); 
		return is.getImage(id); 
	}
	
	@GetMapping("/") 
	@CrossOrigin
	public List<Image> getImages(){
		return is.getImages();
	}
	 
	@GetMapping("/images") 
	@CrossOrigin
	public ResponseEntity<List<ResponseEntity<byte[]>>> getImageFiles(){
		return is.getImageFiles();
	}
	
}