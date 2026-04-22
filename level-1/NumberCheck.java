import java.util.Scanner;

public class NumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Step 1: Define integer array of 5 elements
        int[] numbers = new int[5];
        
        // Get user input
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }
        
        System.out.println("\n--- Results ---");
        
        // Step 2 & 3: Loop through array and check
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                // Positive - check even or odd
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive and Even");
                } else {
                    System.out.println(numbers[i] + " is Positive and Odd");
                }
            } else if (numbers[i] < 0) {
                // Negative
                System.out.println(numbers[i] + " is Negative");
            } else {
                // Zero
                System.out.println(numbers[i] + " is Zero");
            }
        }
        
        // Step 4: Compare first and last element
        System.out.println("\n--- Comparing First and Last Element ---");
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First element " + numbers[0] + 
                             " is EQUAL to last element " + 
                              numbers[numbers.length - 1]);
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element " + numbers[0] + 
                             " is GREATER than last element " + 
                              numbers[numbers.length - 1]);
        } else {
            System.out.println("First element " + numbers[0] + 
                             " is LESS than last element " + 
                              numbers[numbers.length - 1]);
        }
        
        sc.close();
    }
}