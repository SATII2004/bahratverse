package com.bharatverse.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bharatverse.backend.entity.DynastySite;

@Repository
public interface DynastySiteRepository  extends JpaRepository<DynastySite, Long>
{
	

}
