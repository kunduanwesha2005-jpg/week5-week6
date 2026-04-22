import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Step 1: Take input
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        // Handle negative numbers
        if (number < 0) {
            number = -number;
        }

        // Step 2: Find the count of digits
        long temp = number;
        int count = 0;
        while (temp != 0) {
            temp = temp / 10;
            count++;
        }
        System.out.println("Total digits in number: " + count);

        // Step 3: Find digits and save in array
        int[] digits = new int[count];
        temp = number;
        int index = count - 1;

        while (temp != 0) {
            digits[index] = (int)(temp % 10);  // Extract last digit
            temp = temp / 10;                   // Remove last digit
            index--;
        }

        // Print digits array
        System.out.print("Digits array           : ");
        for (int i = 0; i < count; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.println();

        // Step 4: Find frequency of each digit using frequency array of size 10
        int[] frequency = new int[10];  // Index 0-9 represents digit 0-9

        for (int i = 0; i < count; i++) {
            frequency[digits[i]]++;     // Increase frequency of that digit
        }

        // Step 5: Display frequency of each digit
        System.out.println("\n===== Digit Frequency =====");
        for (int i = 0; i <= 9; i++) {
            if (frequency[i] > 0) {     // Only show digits that appear
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }

        scanner.close();
    }
}