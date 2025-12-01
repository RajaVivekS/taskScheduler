package com.rajavivek.task_scheduler.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rajavivek.task_scheduler.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

	boolean findByPassword(String password);

}
