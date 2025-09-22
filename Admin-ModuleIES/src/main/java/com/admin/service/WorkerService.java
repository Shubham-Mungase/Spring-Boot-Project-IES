package com.admin.service;

import java.util.List;

import com.admin.entity.WorkerEntity;

public interface WorkerService {

	public WorkerEntity createAccount(WorkerEntity entity);
	public List<WorkerEntity> getAllAccounts();
	public WorkerEntity getWorkerAccount(Integer id);
	public WorkerEntity updateWorkerAccount(WorkerEntity entity);
	public boolean deleteAccount(Integer id);;
}
