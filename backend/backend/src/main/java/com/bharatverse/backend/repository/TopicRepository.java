package com.bharatverse.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bharatverse.backend.entity.Topic;

public interface TopicRepository extends JpaRepository<Topic, Long>
{

}
