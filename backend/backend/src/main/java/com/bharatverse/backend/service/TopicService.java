package com.bharatverse.backend.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.bharatverse.backend.repository.TopicRepository;
import com.bharatverse.backend.entity.Topic;

@Service
public class TopicService 
{
	private final TopicRepository topicRepository;
	
	public TopicService(TopicRepository topicRepository)
	{
		this.topicRepository = topicRepository;
	}
	
	public List<Topic> getAllTopics()
	{
		return topicRepository.findAll();
	}
	
	//create topic
	public Topic createTopic(Topic t)
	{
		return topicRepository.save(t);
	}
    
	//Getting topic by specific id
	public Topic getTopicById(Long id)
	{
		return topicRepository.findById(id).orElse(null);
	}
	
	//Update an existing topic
	public Topic updateTopic(Long id, Topic topicDetails)
	{
		Topic existingTopic = topicRepository.findById(id).orElse(null);
		
		if (existingTopic != null)
		{
			existingTopic.setTitle(topicDetails.getTitle());
			existingTopic.setDescription(topicDetails.getDescription());
			existingTopic.setTags(topicDetails.getTags());
			existingTopic.setImageUrl(topicDetails.getImageUrl());
			existingTopic.setDocUrl(topicDetails.getDocUrl());
			existingTopic.setDynastyId(topicDetails.getDynastyId());
			
			return topicRepository.save(existingTopic);
		}
		
		return null;
	}
	
	
	//Deleting a Site
	public void deleteTopic(Long id)
	{
		topicRepository.deleteById(id);
	}
}
