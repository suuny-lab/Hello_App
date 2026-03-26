import java.util.Scanner;

public class Hello_App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name (or press Enter for default): ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            name = "World";
        }
        System.out.println("Hello, " + name + "!");
        scanner.close();
    }
}