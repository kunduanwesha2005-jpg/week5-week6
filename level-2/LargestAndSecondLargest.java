import java.util.Scanner;

public class LargestAndSecondLargest {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // Step 1: Take user input
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        // Step 2: Define array with maxDigit size
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        
        // Step 3: index variable
        int index = 0;
        
        // Step 4 & 5 & 6: Loop to extract digits
        while (number != 0) {
            digits[index] = number % 10;   // Remove last digit and store
            number = number / 10;          // Remove last digit from number
            index++;                       // Increment index
            
            if (index == maxDigit) {       // Break if array is full
                break;
            }
        }
        
        // Step 7: Variables for largest and second largest
        int largest = 0;
        int secondLargest = 0;
        
        // Step 8: Loop to find largest and second largest
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;   // Old largest becomes second largest
                largest = digits[i];       // Update largest
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i]; // Update second largest
            }
        }
        
        // Step 9: Display results
        System.out.println("Digits stored in array:");
        for (int i = 0; i < index; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.println();
        System.out.println("Largest digit       : " + largest);
        System.out.println("Second Largest digit: " + secondLargest);
        
        scanner.close();
    }
}