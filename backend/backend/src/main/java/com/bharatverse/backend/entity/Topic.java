package com.bharatverse.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="topics")
@Data
public class Topic 
{
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
	
	@Column(nullable=false)
	private String title;
	
	@Column(columnDefinition="TEXT")
	private String description;
	
	private String tags;
	
	private String imageUrl;
	
	private String docUrl;
	
	private Long dynastyId;
	
	
	

}
