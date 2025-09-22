package com.shubham.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.entity.DcIncomeEntity;

public interface DcIncomeRepository extends JpaRepository<DcIncomeEntity, Integer> {
	

}
