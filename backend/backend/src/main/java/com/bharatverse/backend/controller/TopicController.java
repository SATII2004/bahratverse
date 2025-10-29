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

import com.bharatverse.backend.entity.Topic;
import com.bharatverse.backend.service.TopicService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/topics")
public class TopicController 
{
	
    private final TopicService topicService;
	
	public TopicController(TopicService topicService)
	{
		this.topicService=topicService;
	}
	
	@GetMapping()
	public List<Topic>getAllTopics()
	{
		return topicService.getAllTopics();
	}
	
	
	@PostMapping()
	public Topic createTopic(@RequestBody Topic t)
	{
		return topicService.createTopic(t);
		
	}
	
	
	@GetMapping("/{id}")
	public Topic getTopicById(@PathVariable Long id)
	{
		return topicService.getTopicById(id);
	}
	
	
	@PutMapping("/{id}")
	public Topic updateTopic(@PathVariable Long id, @RequestBody Topic topicDetails)
	{
		return topicService.updateTopic(id,topicDetails);
	}
	
	
	@DeleteMapping("/{id}")
	public void deleteTopic(@PathVariable Long id)
	{
		topicService.deleteTopic(id);
	}
	
	

}
