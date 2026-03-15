package com.task.controller;

import java.util.Scanner;

import com.task.model.Task;
import com.task.service.TaskService;

public class Main {
	private int idQounter = 1;
	private TaskService service;
	private Scanner sc;

	Main(TaskService service, Scanner sc) {
		this.service = service;
		this.sc = sc;
	}

	public void Menu() {
		System.out.println("\n1.createTask");
		System.out.println("2.deleteTask");
		System.out.println("3.editTitle");
		System.out.println("4.completeTask");
		System.out.println("5.displayTask");
		System.out.println("6.exit");
	}

	public void registerTask() {
		sc.nextLine();
		System.out.print("Task title >");
		String title = sc.nextLine();
		Task task = new Task(idQounter++, title);
		service.createTask(task);
	}

	public void unregistTask() {
		System.out.print("Task id >");
		int id = sc.nextInt();
		service.deleteTask(id);
	}

	public void displayTask() {
		service.displayTask();
	}

	public void findTaskById() {
		System.out.print("Task id >");
		int id = sc.nextInt();
		service.findTask(id);
	}

	public void completeTask() {
		System.out.print("Task id >");
		int id = sc.nextInt();
		service.completeTask(id);
	}

	public void editTitle() {
		System.out.print("Task id >");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Edit to >");
		String newTitle = sc.nextLine();
		service.updateTaskTitle(id, newTitle);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TaskService service = new TaskService();
		Main n = new Main(service, sc);
		boolean running = true;
		while (running) {
			n.Menu();
			int select = sc.nextInt();
			switch(select) {
				case 1:
					n.registerTask();
					break;
				case 2:
					n.unregistTask();
					break;
				case 3:
					n.editTitle();
					break;
				case 4:
					n.completeTask();
					break;
				case 5:
					n.displayTask();
					break;
				case 6:
					running = false;
					break;
				
				default:
					System.out.println("Invalid");
			}
		}

	}
}
