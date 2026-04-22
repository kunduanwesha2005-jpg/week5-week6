import java.util.Scanner;

public class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Define arrays for names, ages and heights
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        // Step 2: Take user input for age and height
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for " + names[i] + ":");
            System.out.print("  Age    : ");
            ages[i] = sc.nextInt();
            System.out.print("  Height : ");
            heights[i] = sc.nextDouble();
        }

        // Step 3: Find youngest and tallest
        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < 3; i++) {
            // Find youngest
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            // Find tallest
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Step 4: Display results
        System.out.println("\n--- Results ---");
        System.out.println("Youngest friend : " + names[youngestIndex] +
                         " with age " + ages[youngestIndex]);
        System.out.println("Tallest friend  : " + names[tallestIndex] +
                         " with height " + heights[tallestIndex]);

        sc.close();
    }
}