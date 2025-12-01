package com.rajavivek.task_scheduler.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.rajavivek.task_scheduler.entity.Task;
import com.rajavivek.task_scheduler.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReminderService {

    private final TaskRepository taskRepo;
    private final EmailService emailService;

    @Scheduled(cron = "0 0 9 * * ?") // Runs every day at 9 AM
    public void checkTasks() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        List<Task> tasks = taskRepo.findByCompletedFalseAndDueDate(tomorrow);

        tasks.forEach(task ->
            emailService.sendReminder(task.getUser().getEmail(), task.getTaskName(), task.getDueDate())
        );
    }
}
