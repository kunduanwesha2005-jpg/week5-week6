import java.util.Scanner;

public class VotingCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] ages = new int[10]; // Step 1: array of 10 ints

        // Take input for all 10 students
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i+1) + ": ");
            ages[i] = sc.nextInt();
        }

        // Step 2: loop and check each age
        for (int age : ages) {
            if (age < 0) {
                System.out.println("Invalid age");
            } else if (age >= 18) {
                System.out.println("The student with the age "
                    + age + " can vote.");
            } else {
                System.out.println("The student with the age "
                    + age + " cannot vote.");
            }
        }

        sc.close();
    }
}