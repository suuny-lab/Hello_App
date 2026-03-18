package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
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
