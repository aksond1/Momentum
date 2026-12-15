import templates.habit_tracker.HabitApp;
import templates.task_tracker.TaskApp;

import java.util.Scanner;

public class App {

    private final User user;
    private final Scanner scanner;

    public App(User user, Scanner scanner) {
        this.user = user;
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;

        while (running) {
            showMainMenu();

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> new HabitApp(scanner).start();
                case "2" -> new TaskApp(scanner).start();
                case "3" -> running = false;
                default -> System.out.println("Please choose a valid option");
            }
        }

        System.out.println("Goodbye, " + user.getUsername());
        scanner.close();
    }

    private void showMainMenu() {
        System.out.println();
        System.out.println("MOMENTUM");
        System.out.println("Welcome, " + user.getUsername());
        System.out.println();
        System.out.println("Choose an option to continue:");
        System.out.println("1. Habit Tracker");
        System.out.println("2. Task Tracker");
        System.out.println("3. Exit");
        System.out.println();
        System.out.print("Choose an option: ");
    }
}
