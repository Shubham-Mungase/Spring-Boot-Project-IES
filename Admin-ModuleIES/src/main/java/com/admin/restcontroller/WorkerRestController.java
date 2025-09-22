package com.admin.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin.client.SsnApi;
import com.admin.entity.WorkerEntity;
import com.admin.service.WorkerService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/worker")
public class WorkerRestController {
	
	
	private WorkerService service;
	
	@Autowired
	private SsnApi ssnApi;

	public WorkerRestController(WorkerService service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/insert")
	public ResponseEntity<?> saveWorker(@RequestBody WorkerEntity entity)
	{
		WorkerEntity city = ssnApi.getCity(entity);
		entity.setCity(city.getCity());
		WorkerEntity account = service.createAccount(entity);
		if(account.getCity()!=null)
			return ResponseEntity.status(HttpStatus.CREATED).body(account);
		return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Sorry unable to create your account...!");
	}
	
	@GetMapping("/all-workers")
	public ResponseEntity<?> getAllWorkers()
	{
		List<WorkerEntity> allAccounts = service.getAllAccounts();
		if (allAccounts!=null) {
			return ResponseEntity.status(HttpStatus.FOUND).body(allAccounts);
		}
		return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Records are not Found");
	}
	
	@GetMapping("/worker{id}")
	public ResponseEntity<?> getWorker(@PathParam("id") Integer id)
	{
		WorkerEntity workerAccount = service.getWorkerAccount(id);
		if (workerAccount!=null) {
			return ResponseEntity.status(HttpStatus.FOUND).body(workerAccount);
		}
		return (ResponseEntity<?>) ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sorry you account is not exist...!");
		
	}
	@PutMapping("/update-info{id}")
	public ResponseEntity<?> updateWorkerInfo(@RequestBody WorkerEntity entity)
	{
		WorkerEntity city = ssnApi.getCity(entity);
		entity.setCity(city.getCity());
		WorkerEntity updateWorkerAccount = service.updateWorkerAccount(entity);
		if (updateWorkerAccount!=null) {
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(updateWorkerAccount);
		}
		return (ResponseEntity<?>) ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sorry we are unable to update you account please try again...!");
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteWorker(@PathParam("id") Integer id)
	{
		boolean deleteAccount = service.deleteAccount(id);
		if(deleteAccount)
			return ResponseEntity.status(HttpStatus.OK).body("Record Deleted Successsfully");
		return ResponseEntity.status(HttpStatus.OK).body("Record unable to delete");
		
	}
	
	

}
