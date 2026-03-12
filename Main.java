import java.util.ArrayList;
import java.util.Scanner;

class Task {
	private int id;
	private String title;
	private boolean isDone;

	Task(int id, String title) {
		this.id = id;
		this.title = title;
		this.isDone = false;
	}

	boolean isDone() {
		return isDone;
	}

	void complete() {
		this.isDone = true;
	}

	int getID() {
		return this.id;
	}

	String getTitle() {
		return this.title;
	}

	public String toString() {
		return "[" + id + "] " + title + " | " + (isDone ? "Done" : "Not yet");
	}

}

class TaskManager {
	private ArrayList<Task> task = new ArrayList<>();
	private int idQounter = 1;

	Task findTaskById(int id) {
		for (Task t : task) {
			if (id == t.getID()) {
				return t;
			}
		}
		return null;
	}

	void addTask(String name) {
		task.add(new Task(idQounter++, name));
	}

	void deleteTask(int id) {
		Task t = findTaskById(id);
		if (t != null) {
			task.remove(t);
		}
		else {
			System.out.println("Invalid");
		}
	}

	void completeTask(int id) {
		Task t = findTaskById(id);
		if (t != null) {
			t.complete();
		}
		else {
			System.out.println("Invalid");
		}
	}

	void displayTask() {
		if (task.isEmpty()) {
			System.out.println("No task to do");
		}
		for (Task t : task) {
			System.out.println(t);
		}
	}

	void displayCompletedTask() {
		for (Task t : task) {
			if (t.isDone()) {
				System.out.println(t);
			}
		}
	}

}

class Menu {
	Scanner sc;

	Menu(TaskManager Manager, Scanner sc) {
		this.sc = sc;
		this.Manager = Manager;
	}

	void menuBar() {
		System.out.println("1.Create task");
		System.out.println("2.Delete task");
		System.out.println("3.Complete a task");
		System.out.println("4.Display task");
		System.out.println("5.Display completed task");
		System.out.println("6.Exit");
	}
	void createTask() {
		sc.nextLine();
		System.out.print("Task title > ");
		String name = sc.nextLine();
		Manager.addTask(name);
	}

	void deleteTask() {
		System.out.print("Task id > ");
		int id = sc.nextInt();
		Manager.deleteTask(id);
	}

	void completeTask() {
		System.out.print("Task id > ");
		int id = sc.nextInt();
		Manager.completeTask(id);
	}

	void getDisplayTask() {
		System.out.println("===============");
		Manager.displayTask();
		System.out.println();
	}

	void getCompletedTask() {
		System.out.println("===============");
		Manager.displayCompletedTask();
		System.out.println();
	}
}
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TaskManager Manager = new TaskManager();
		Menu menu = new Menu(Manager,sc);
		boolean running = true;

		while (running) {
			menu.menuBar();
			System.out.print("> ");
			int select = sc.nextInt();
			switch (select) {
				case 1:
					menu.createTask();
					break;
				case 2:
					menu.deleteTask();
					break;
				case 3:
					menu.completeTask();
					break;
				case 4:
					menu.getDisplayTask();
					break;
				case 5:
					menu.getCompletedTask();
					break;
				case 6:
					running = false;
					break;
			
				default:
					System.out.println("Invalid input");
					break;
			}
			
		}

	}
}
