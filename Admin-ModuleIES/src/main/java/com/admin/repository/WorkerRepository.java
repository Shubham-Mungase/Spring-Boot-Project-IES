package com.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.admin.entity.WorkerEntity;
@Repository
public interface WorkerRepository extends JpaRepository<WorkerEntity, Integer>{

}
