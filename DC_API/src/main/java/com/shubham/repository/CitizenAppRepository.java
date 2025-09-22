package com.shubham.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.entity.CitizenAppEntity;

public interface CitizenAppRepository extends JpaRepository<CitizenAppEntity, Integer>{

}
