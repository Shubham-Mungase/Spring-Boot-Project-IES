package com.admin.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.admin.entity.WorkerEntity;
import com.admin.repository.WorkerRepository;
import com.admin.service.WorkerService;

@Service
public class WorkerServiceImpl implements WorkerService{

	@Autowired
	private WorkerRepository repository;
	
	
	@Override
	public WorkerEntity createAccount(WorkerEntity entity) {
		
		WorkerEntity status = repository.save(entity);
		return status;
	}

	@Override
	public List<WorkerEntity> getAllAccounts() {
		List<WorkerEntity> all = repository.findAll();
		return all;
	}

	@Override
	public WorkerEntity getWorkerAccount(Integer id) {
		return repository.findById(id).get();
	}

	@Override
	public WorkerEntity updateWorkerAccount(WorkerEntity entity) {
		return repository.save(entity);
	}

	@Override
	public boolean deleteAccount(Integer id) {
		repository.deleteById(id);
		return true;
	}
	
	
	

}
