package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int userInput = my_scan(scanner);
        int result = Integer.MIN_VALUE;

        if (userInput < 47) {
            result = fibonacciCalculate(userInput);
        }
        print(result);
    }

    private static int my_scan(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }

    private static int fibonacciCalculate(int num) {
        if (num == Integer.MIN_VALUE) return Integer.MIN_VALUE;
        if (num < 0) return -1;
        if (num == 1 || num == 0) return num;
        int result = fibonacciCalculate(num - 1) + fibonacciCalculate(num - 2);
        return result < 0 ? Integer.MIN_VALUE : result;
    }

    private static void print(int result) {
        if (result == -1) {
            System.out.println("Negative input");
        } else if (result == Integer.MIN_VALUE) {
            System.out.println("Too large number");
        } else {
            System.out.printf("%d", result);
        }
    }
}