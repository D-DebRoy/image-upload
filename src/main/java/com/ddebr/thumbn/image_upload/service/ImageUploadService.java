package com.ddebr.thumbn.image_upload.service;

import java.io.File;
import java.sql.Date;

import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ddebr.thumbn.image_upload.model.FullImages;
import com.ddebr.thumbn.image_upload.repository.ImageUploadRepository;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;
////
//import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

@Service
public class ImageUploadService {
//	
	@Autowired
	ImageUploadRepository imageUploadRepository;
	
	@Autowired
	RabbitMQProducerService rabbitMQProducerService;

	String accessKey = "AKIAYVCY7FK4ULC3KHFM";
	String secretKey = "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";
	AwsCredentials credentials = AwsBasicCredentials.create(accessKey, secretKey);
//	
	String regionName = "ca-central-1";

	public boolean uploadImage(File file) throws Exception {
		String bucketName = "ddebr-s3-image-bucket";
		try {
		S3Client s3Client = S3Client
		  .builder()
		  .region(Region.of(regionName))
		  .credentialsProvider(StaticCredentialsProvider.create(credentials))
		  .build();
		//PutObjectRequest request = PutObjectRequest.builder().build();
			s3Client.putObject(request -> 
			  request
			    .bucket(bucketName)
			    .key(file.getName())
			    .ifNoneMatch("*"), 
			  file.toPath());
			LocalDate localDate = LocalDate.now();
			java.sql.Date today = java.sql.Date.valueOf(localDate);
			FullImages fullImage = new FullImages("xyz@abc.com", file.getName(), today);
			
			fullImage=imageUploadRepository.save(fullImage);
			return rabbitMQProducerService.sendMessage(String.valueOf(fullImage.getImageId()));
			
		} catch (S3Exception exception) {
		    throw exception;
		}
		
	}

}
