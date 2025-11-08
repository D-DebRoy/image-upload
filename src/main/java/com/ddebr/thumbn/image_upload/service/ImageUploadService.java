package com.ddebr.thumbn.image_upload.service;

import java.io.File;

//import org.apache.http.HttpStatus;
//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
//
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

@Service
public class ImageUploadService {
//	

	String aK = "";
	String sK = "";
	AwsCredentials credentials = AwsBasicCredentials.create(aK, sK);
//	
	String regionName = "ca-central-1";
//	

//	
//	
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
		} catch (S3Exception exception) {
		    throw exception;
		}
		return true;
	}

}
