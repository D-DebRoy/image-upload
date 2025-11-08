package com.ddebr.thumbn.image_upload.controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.ddebr.thumbn.image_upload.service.ImageUploadService;

import io.netty.handler.codec.http.HttpRequest;

@Controller
public class ImageUploadController {
	
	@Autowired
	ImageUploadService uploadService;
	
	 @GetMapping("/uploadView")
	    public String showUploadPage() {
	        return "uploadImage";
	    }
	 
	 
	 @PostMapping("/upload")
	    public void uploadImage(@RequestParam("images") MultipartFile[] images ) throws Exception {
		for(MultipartFile image : images) {
			if(!image.isEmpty()) {
				File file = new File(System.getProperty("java.io.tmpdir") + File.separator + image.getOriginalFilename());
				image.transferTo(file);
				uploadService.uploadImage(file);
			}
		}
		 
//		 File file = File.createTempFile("1st", ".png");
//		 Files.copy(new ClassPathResource("images/1st.png").getInputStream(),
//		            file.toPath(), StandardCopyOption.REPLACE_EXISTING);
		
	       
	    }
	
	 

}
