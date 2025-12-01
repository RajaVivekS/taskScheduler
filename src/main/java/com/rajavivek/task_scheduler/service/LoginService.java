package com.rajavivek.task_scheduler.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rajavivek.task_scheduler.entity.User;
import com.rajavivek.task_scheduler.repository.UserRepository;

@Service
public class LoginService {
	
	@Autowired
	UserRepository userRepository;

	public boolean validateLogin(String email, String password) {
		
		Optional<User> byId = userRepository.findById(email);
		if(byId.isPresent()) {
			return  byId.get().getPassword().equals(password);
		}
		return email.equals(password);
	}

	public void signup(User user) {
		userRepository.save(user);		
	}

}
