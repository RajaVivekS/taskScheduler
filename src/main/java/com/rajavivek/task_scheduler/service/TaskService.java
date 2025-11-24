package com.rajavivek.task_scheduler.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rajavivek.task_scheduler.entity.Task;
import com.rajavivek.task_scheduler.repository.TaskRepository;

@Service
public class TaskService {
	
	@Autowired
	TaskRepository taskRepository;
	
	public List<Task> getAllTasks(){
		
		//return Arrays.asList(new Task(1, "Task1", LocalDate.now(), false), new Task(2, "Task2", LocalDate.now(), false),new Task(3, "Task3", LocalDate.now(), false));
		return taskRepository.findAll();
	}

	public Task findById(int id) {
		return taskRepository.findById(id).get();
	}

	public Task saveTask(Task task) {
		return taskRepository.save(task);
	}

	public void deleteById(int id) {
		taskRepository.deleteById(id);
		
	}

}
