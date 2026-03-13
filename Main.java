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
		return id;
	}

	String getTitle() {
		return title;
	}
	
	void updateTitle(String newTitle) {
		this.title = newTitle;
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

	void searchTask(int id) {
		Task t = findTaskById(id);
		if (t != null) {
			System.out.println(t);
		}
		else {
			System.out.println("Invalid");
		}
	}

	void editTask(int id, String newTitle) {
		Task t = findTaskById(id);
		if (t != null) {
			t.updateTitle(newTitle);;
		}
		else {
			System.out.println("Invalid");
		}
	}

}

class Menu {
	TaskManager Manager = new TaskManager();
	Scanner sc;
	Menu(Scanner sc) {
		this.sc = sc;
	}

	void menuBar() {
		System.out.println("1.Create task");
		System.out.println("2.Delete task");
		System.out.println("3.Complete a task");
		System.out.println("4.Search task");
		System.out.println("5.Edit task");
		System.out.println("6.Display task");
		System.out.println("7.Display completed task");
		System.out.println("8.Exit");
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

	void getSearch() {
		System.out.print("Task id > ");
		int id = sc.nextInt();
		Manager.searchTask(id);
		System.out.println();
	}

	void getEdit() {
		System.out.print("Task id > ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Edit title to > ");
		String newTitle = sc.nextLine();
		Manager.editTask(id, newTitle);
	}
}
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Menu menu = new Menu(sc);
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
					menu.getSearch();
					break;
				case 5:
					menu.getEdit();
					break;
				case 6:
					menu.getDisplayTask();
					break;
				case 7:
					menu.getCompletedTask();
					break;
				case 8:
					running = false;
					break;
			
				default:
					System.out.println("Invalid input");
					break;
			}
			
		}

	}
}
