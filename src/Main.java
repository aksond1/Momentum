import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User("aksond1");

        App app = new App(user, scanner);
        app.start();

        scanner.close();
    }
}