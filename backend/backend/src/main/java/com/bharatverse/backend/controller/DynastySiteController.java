package com.bharatverse.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bharatverse.backend.entity.DynastySite;
import com.bharatverse.backend.service.DynastySiteService;

@RestController
@RequestMapping("/api/sites")
@CrossOrigin("*")
public class DynastySiteController 
{
	private final DynastySiteService siteService;
	
	public DynastySiteController(DynastySiteService siteService)
	{
		this.siteService=siteService;
	}
	
	@GetMapping()
	public List<DynastySite>getAllSites()
	{
		return siteService.getAllSites();
	}
	
	
	@PostMapping()
	public DynastySite createSite(@RequestBody DynastySite site)
	{
		return siteService.createSite(site);
		
	}
	
	
	@GetMapping("/{id}")
	public DynastySite getSiteById(@PathVariable Long id)
	{
		return siteService.getSiteById(id);
	}
	
	
	@PutMapping("/{id}")
	public DynastySite updateSite(@PathVariable Long id, @RequestBody DynastySite siteDetails)
	{
		return siteService.updateSite(id,siteDetails);
	}
	
	
	@DeleteMapping("/{id}")
	public void deleteSite(@PathVariable Long id)
	{
		siteService.deleteSite(id);
	}
	
	
	
	
	
	

}
