package com.bharatverse.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="dynasty_sites")
@Data
public class DynastySite 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	
	@Column(nullable=false)
	private String name;
		
	@Column(columnDefinition="TEXT")
	private String description;
		
	private Double lat;
		
	private Double lng;
	
	private String imageUrl;
		
	private String timeline;
		
	private String category;
		
		
		
		
		
		

}
