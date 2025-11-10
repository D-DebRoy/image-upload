package com.ddebr.thumbn.image_upload.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.pers
import lombok.Data;
import lombok.Getter;

@Entity
@Data
public class FullImages {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer imageId;
    private String emailId;
    private String fileName;
    private Date uploadDate;
    
    
	public FullImages(String emailId, String fileName, Date uploadDate) {
		super();
		this.emailId = emailId;
		this.fileName = fileName;
		this.uploadDate = uploadDate;
	}


	public Integer getImageId() {
		return imageId;
	}
    
   

}
