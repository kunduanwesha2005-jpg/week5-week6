import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create array of 10 elements of type double
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        System.out.println("Enter up to 10 numbers.");
        System.out.println("Enter 0 or negative number to stop.");
        System.out.println("-----------------------------------");

        // Step 2: Infinite while loop
        while (true) {

            System.out.print("Enter number " + (index + 1) + ": ");
            double userInput = sc.nextDouble();

            // Step 3: Check if user entered 0 or negative number
            if (userInput <= 0) {
                System.out.println("You entered 0 or negative. Stopping...");
                break;
            }

            // Step 4: Break if index reaches 10
            if (index == 10) {
                System.out.println("Array is full. Stopping...");
                break;
            }

            // Step 5: Assign number to array and increment index
            numbers[index] = userInput;
            index++;
        }

        System.out.println("\n--- Numbers You Entered ---");

        // Step 6: Loop to get values and add to total
        for (int i = 0; i < index; i++) {
            System.out.println("Number " + (i + 1) + ": " + numbers[i]);
            total = total + numbers[i];
        }

        // Step 7: Display total
        System.out.println("-----------------------------------");
        System.out.println("Total numbers entered : " + index);
        System.out.println("Sum of all numbers    : " + total);

        sc.close();
    }
}