package com.rajavivek.task_scheduler.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.rajavivek.task_scheduler.entity.Task;
import com.rajavivek.task_scheduler.entity.User;
import com.rajavivek.task_scheduler.service.LoginService;
import com.rajavivek.task_scheduler.service.TaskService;

@Controller
public class TaskController {

	@Autowired
	LoginService loginService;

	@Autowired
	TaskService taskService;

	@GetMapping("/")
	public String showIndexPage() {
		return "index";
	}

	@GetMapping("/login")
	public String showLogin() {
		return "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String email, @RequestParam String password, ModelMap map) {
		boolean validateLogin = loginService.validateLogin(email, password);
		if (validateLogin) {
			map.put("username", email);
			return "home";
		} else {
			return "redirect:/login";
		}
	}

	@GetMapping("/signup")
	public String showsignup() {
		return "signup";
	}

	@PostMapping("/signup")
	public String signup(@RequestBody User user) {
		loginService.signup(user);
		return "redirect:/login";
	}

	@GetMapping("task-list")
	public String showTaskList(ModelMap map) {
		List<Task> allTasks = taskService.getAllTasks();
		map.put("allTasks", allTasks);
		return "tasks";

	}
	
	@GetMapping("create-task")
	public String showCreateTask() {
		return "createtask";
	}

	@PostMapping("/create-task")
	public String createTask(@ModelAttribute Task task) {
		task.setCompleted(false);
		taskService.saveTask(task);
		return "redirect:/task-list";
	}

	@PutMapping("/{id}/complete")
	public String markAsComplete(@PathVariable int id) {
		Task task = taskService.findById(id);
		task.setCompleted(true);
		taskService.saveTask(task);
		return "redirect:/task-list";
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
		taskService.deleteById(id);
		return "redirect:/task-list";
	}

}
