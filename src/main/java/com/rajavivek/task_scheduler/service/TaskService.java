package com.rajavivek.task_scheduler.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rajavivek.task_scheduler.entity.Task;
import com.rajavivek.task_scheduler.entity.User;
import com.rajavivek.task_scheduler.repository.TaskRepository;
import com.rajavivek.task_scheduler.repository.UserRepository;

@Service
public class TaskService {
	
	@Autowired
	TaskRepository taskRepository;
	@Autowired
	UserRepository userRepository;
	
	public List<Task> getAllTasks(String email){
		
		return taskRepository.findByUserEmail(email);

	}

	public Task findById(int id) {
		return taskRepository.findById(id).get();
	}

	public Task saveTask(String loggedEmail, Task task) {
		
		 User user = userRepository.findById(loggedEmail)
		            .orElseThrow(() -> new RuntimeException("User not found: " + loggedEmail));
		task.setUser(user);
		return taskRepository.save(task);
	}

	public void deleteById(String loggedEmail, int id) {
		Optional<Task> taskbyId = taskRepository.findByIdAndUserEmail(id,loggedEmail );
		if(taskbyId.isPresent()) {
			taskRepository.deleteById(id);
		}		
		
	}

}
