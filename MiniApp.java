import java.util.Random;
import java.util.Scanner;

public class MiniApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Welcome, " + name + "!");

        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Calculator");
            System.out.println("2. Guess the Number");
            System.out.println("3. Multiplication Table");
            System.out.println("4. Exit");
            System.out.print("Choose (1-4): ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    calculator(sc);
                    break;
                case 2:
                    guessGame(sc);
                    break;
                case 3:
                    table(sc);
                    break;
                case 4:
                    System.out.println("Goodbye, " + name + "!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        sc.close();
    }

    // Simple calculator
    static void calculator(Scanner sc) {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter operator (+ - * /): ");
        char op = sc.next().charAt(0);
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        double result = 0;
        boolean ok = true;

        if (op == '+') result = a + b;
        else if (op == '-') result = a - b;
        else if (op == '*') result = a * b;
        else if (op == '/') {
            if (b == 0) {
                System.out.println("Cannot divide by zero!");
                ok = false;
            } else {
                result = a / b;
            }
        } else {
            System.out.println("Unknown operator.");
            ok = false;
        }

        if (ok) System.out.println("Result: " + result);
    }

    // Guess a random number between 1 and 20
    static void guessGame(Scanner sc) {
        int secret = new Random().nextInt(20) + 1;
        int tries = 0;
        int guess = 0;

        System.out.println("I'm thinking of a number between 1 and 20.");
        while (guess != secret) {
            System.out.print("Your guess: ");
            guess = sc.nextInt();
            tries++;

            if (guess < secret) System.out.println("Too low!");
            else if (guess > secret) System.out.println("Too high!");
        }
        System.out.println("Correct! You got it in " + tries + " tries.");
    }

    // Print a multiplication table
    static void table(Scanner sc) {
        System.out.print("Which number? ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}