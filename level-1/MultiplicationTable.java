import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get integer input and store in number variable
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Define integer array to store results from 1 to 10
        int[] table = new int[10];

        // Step 2: Run loop from 1 to 10 and store results
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        // Step 3: Display result from array
        System.out.println("\nMultiplication Table of " + number + ":");
        System.out.println("----------------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " x " + (i + 1) + " = " + table[i]);
        }

        sc.close();
    }
}