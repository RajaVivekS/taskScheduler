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
import org.springframework.web.bind.annotation.RequestParam;

import com.rajavivek.task_scheduler.entity.Task;
import com.rajavivek.task_scheduler.entity.User;
import com.rajavivek.task_scheduler.service.LoginService;
import com.rajavivek.task_scheduler.service.TaskService;

import jakarta.servlet.http.HttpSession;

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
	public String login(@RequestParam String email, @RequestParam String password, ModelMap map, HttpSession session) {
		boolean validateLogin = loginService.validateLogin(email, password);
		if (validateLogin) {
			map.put("username", email);
			session.setAttribute("email", email);
			return "redirect:/home";
		} else {
			return "redirect:/login";
		}
	}
	
	@GetMapping("/home")
	public String showHome(HttpSession session, ModelMap map) {
	    String loggedEmail = (String) session.getAttribute("email");
	    if (loggedEmail == null) {
	        return "redirect:/login";
	    }
	    map.put("username", loggedEmail);
	    return "home";
	}


	@GetMapping("/signup")
	public String showsignup() {
		return "signup";
	}

	@PostMapping("/signup")
	public String signup(@ModelAttribute User user) {
		loginService.signup(user);
		return "redirect:/login";
	}

	@GetMapping("task-list")
	public String showTaskList(HttpSession session, ModelMap map) {
		String loggedEmail = (String) session.getAttribute("email");
		System.out.println(loggedEmail);
		List<Task> allTasks = taskService.getAllTasks(loggedEmail);
		map.put("allTasks", allTasks);
		return "tasks";

	}
	
	@GetMapping("create-task")
	public String showCreateTask() {
		return "createtask";
	}

	@PostMapping("/create-task")
	public String createTask(HttpSession session, @ModelAttribute Task task) {
		String loggedEmail = (String) session.getAttribute("email");
		task.setCompleted(false);
		taskService.saveTask(loggedEmail, task);
		return "redirect:/task-list";
	}

	@PutMapping("/{id}/complete")
	public String markAsComplete(HttpSession session, @PathVariable int id) {
		String loggedEmail = (String) session.getAttribute("email");
		Task task = taskService.findById(id);
		task.setCompleted(true);
		taskService.saveTask(loggedEmail, task);
		return "redirect:/task-list";
	}
	
	@DeleteMapping("/{id}")
	public String delete(HttpSession session, @PathVariable int id) {
		String loggedEmail = (String) session.getAttribute("email");
		taskService.deleteById(loggedEmail, id);
		return "redirect:/task-list";
	}

}
