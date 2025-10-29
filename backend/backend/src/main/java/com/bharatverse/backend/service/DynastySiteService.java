package com.bharatverse.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bharatverse.backend.repository.DynastySiteRepository;
import com.bharatverse.backend.entity.DynastySite;

@Service
public class DynastySiteService 
{
	private final DynastySiteRepository siteRepository ;
	
	public DynastySiteService(DynastySiteRepository siteRepository)
	{
		this.siteRepository= siteRepository;
	}
	
	//Getting all sites
	public List<DynastySite>getAllSites()
	{
		return siteRepository.findAll();
	}
	
	// Adding a site
	public DynastySite createSite(DynastySite site)
	{
		return siteRepository.save(site);
	}
    
	//Getting site by specific id
	public DynastySite getSiteById(Long id)
	{
		return siteRepository.findById(id).orElse(null);
	}
	
	//Update an existing site
	public DynastySite updateSite(Long id,DynastySite siteDetails)
	{
		DynastySite existingSite=siteRepository.findById(id).orElse(null);
		
		if (existingSite != null)
		{
			existingSite.setName(siteDetails.getName());
			existingSite.setDescription(siteDetails.getDescription());
			existingSite.setLat(siteDetails.getLat());
			existingSite.setLng(siteDetails.getLng());
			existingSite.setImageUrl(siteDetails.getImageUrl());
			existingSite.setTimeline(siteDetails.getTimeline());
			existingSite.setCategory(siteDetails.getCategory());
			
			return siteRepository.save(existingSite);
		
		}
		
		return null;
		
		
	}
	
	
	//Deleting a Site
	public void deleteSite(Long id)
	{
		siteRepository.deleteById(id);
	}
	
	
	
	
	
	
	
	

}
