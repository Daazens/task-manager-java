package com.task.model;

public class Task {
	private int id;
	private String title;
	private boolean isDone;

	public Task(int id, String title) {
		this.title = title;
		this.id = id;
		this.isDone = false;
	}

	public int getId() {
		return id;
	}

	public boolean getDone() {
		return isDone;
	}

	public String getString() {
		return title;
	}

	public void update(String newTitle) {
		this.title = newTitle;
	}

	public void complete() {
		this.isDone = true;
	}

	public String toString() {
		return "[" + id + "] " + title + " | " + (isDone ? "Done" : "On going");
	}
}
