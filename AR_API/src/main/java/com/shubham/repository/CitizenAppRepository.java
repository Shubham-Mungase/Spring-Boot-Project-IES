package com.shubham.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.bindings.CitizenApp;
import com.shubham.entity.CitizenAppEntity;


public interface CitizenAppRepository extends JpaRepository<CitizenAppEntity, Integer>{
	
	
	public CitizenAppEntity findByCitizenSsn(Long citizenSsn);
	
	public List<CitizenAppEntity> findByCreatedBy(Integer createdBy);
}
