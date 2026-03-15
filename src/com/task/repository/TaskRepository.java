package com.task.repository;

import java.util.ArrayList;
import com.task.model.Task;

public class TaskRepository {
	private ArrayList<Task> task = new ArrayList<>();

	public void save(Task title) {
		task.add(title);
		System.out.println("Save");
		System.out.println();
	}

	public void getTask() {
		if (task.isEmpty()) {
			System.out.println("No task");
		}
		else {
			for (Task t : task) {
				System.out.println(t);
			}
		}
	}

	public void delete(Task id) {
		task.remove(id);
		System.out.println("Deleted");
	}

	public Task findById(int id) {
		for (Task t : task) {
			if (id == t.getId()) {
				return t;
			}
		}
		return null;
	}
}
