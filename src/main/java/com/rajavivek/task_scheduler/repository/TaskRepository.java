package com.rajavivek.task_scheduler.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rajavivek.task_scheduler.entity.Task;


@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {

	List<Task> findByCompletedFalseAndDueDate(LocalDate tomorrow);

}
