package com.task.service;

import com.task.model.Task;
import com.task.repository.TaskRepository;

public class TaskService {
	TaskRepository repo = new TaskRepository();

	public void createTask(Task title) {
		repo.save(title);
	}

	public void displayTask() {
		repo.getTask();
	}

	public void test() {
		System.out.println("anjing");
	}

	public void deleteTask(int id) {
		Task t = repo.findById(id);
		if (t != null) {
			repo.delete(t);
		}
		else {
			System.out.print("Invalid");
		}
	}

	public void completeTask(int id) {
		Task t = repo.findById(id);
		if (t != null) {
			t.complete();
		}
		else {
			System.out.println("Invalid");
		}
	}

	public void updateTaskTitle(int id, String newTitle) {
		Task t = repo.findById(id);
		if (t != null) {
			t.update(newTitle);
		}
		else {
			System.out.println("Invalid");
		}
	}		

	public void findTask(int id) {
		Task t = repo.findById(id);
		if (t != null) {
			System.out.println(t);
		}
		else {
			System.out.println("Invalid");
		}
	}
}
