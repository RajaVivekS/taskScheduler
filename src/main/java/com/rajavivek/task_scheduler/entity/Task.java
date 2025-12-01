package com.rajavivek.task_scheduler.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Task {

	@Id
	private int id;
	private String taskName;
	private LocalDate dueDate;
	private boolean completed;

	@ManyToOne
	@JoinColumn(name = "user_email", referencedColumnName = "email")
	private User user;
	

}
