INSERT INTO users (email, password, birthdate) 
VALUES ('rajavivekem@gmail.com', 'password123', CURRENT_DATE);



INSERT INTO task (id, task_name, due_date, completed, user_email)
VALUES (1, 'Task1-FromSQL', CURRENT_DATE, false, 'rajavivekem@gmail.com');

INSERT INTO task (id, task_name, due_date, completed, user_email)
VALUES (2, 'Task2-FromSQL', CURRENT_DATE, false, 'rajavivekem@gmail.com');

INSERT INTO task (id, task_name, due_date, completed, user_email)
VALUES (3, 'Task3-FromSQL', CURRENT_DATE, false, 'rajavivekem@gmail.com');
