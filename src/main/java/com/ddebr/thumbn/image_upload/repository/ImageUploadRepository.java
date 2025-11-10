package com.ddebr.thumbn.image_upload.repository;

import org.springframework.stereotype.Repository;

import com.ddebr.thumbn.image_upload.model.FullImages;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ImageUploadRepository extends JpaRepository<FullImages, Integer>{
	
	

}
