package com.image.mysql.service;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.image.mysql.model.Image;
import com.image.mysql.repository.ImageRepo;

@Service 
public class ImageService { 

	@Autowired
	ImageRepo ir;
	
	public ResponseEntity<Image> addImage(Image image,MultipartFile imageFile) throws IOException{
		image.setImageName(imageFile.getOriginalFilename());
		image.setImageType(imageFile.getContentType());
		image.setImageFile(imageFile.getBytes());
		ir.save(image);
		return new ResponseEntity<>(image,HttpStatus.OK);
	}
	 
	public List<Image> getImages() {
		return ir.findAll();
	}
	
	public ResponseEntity<List<ResponseEntity<byte[]>>> getImageFiles(){
		 List<Image> images=getImages();
		 System.out.println(images);
		 
		 List<ResponseEntity<byte[]>> list = images.stream().map((e)->{
			 return ResponseEntity.ok()
					 .contentType(MediaType.valueOf(e.getImageType()))
					 .body(e.getImageFile());
		 }).toList();
		 
		 return new ResponseEntity<>(list,HttpStatus.OK);
	}
	
	public Image getImageById(int id) {
		return ir.findById(id).orElse(null);
	}
	
	public ResponseEntity<byte[]>  getImage(int id){
		Image image=getImageById(id);
		byte[] imageFile=image.getImageFile(); 
		return ResponseEntity.ok()
				.contentType(MediaType.valueOf(image.getImageType()))
				.body(imageFile);
	}
}


