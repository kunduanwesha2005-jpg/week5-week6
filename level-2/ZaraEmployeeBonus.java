import java.util.Scanner;

public class ZaraEmployeeBonus {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Step 2: Arrays for salary and years of service
        double[] salary = new double[10];
        double[] yearsOfService = new double[10];

        // Step 3: Arrays for new salary and bonus, and total variables
        double[] newSalary = new double[10];
        double[] bonus = new double[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        // Step 4: Input loop with validation
        System.out.println("===== Zara Employee Bonus System =====");
        for (int i = 0; i < 10; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");

            // Salary input with validation
            System.out.print("  Enter salary          : ");
            salary[i] = scanner.nextDouble();
            if (salary[i] <= 0) {
                System.out.println("  Invalid salary! Please enter again.");
                i--;  // Decrement index to retry
                continue;
            }

            // Years of service input with validation
            System.out.print("  Enter years of service: ");
            yearsOfService[i] = scanner.nextDouble();
            if (yearsOfService[i] < 0) {
                System.out.println("  Invalid years of service! Please enter again.");
                i--;  // Decrement index to retry
                continue;
            }
        }

        // Step 5: Calculate bonus, new salary, and totals
        for (int i = 0; i < 10; i++) {

            // Step 1: Bonus rate based on years of service
            double bonusRate = (yearsOfService[i] > 5) ? 0.05 : 0.02;

            bonus[i]     = salary[i] * bonusRate;
            newSalary[i] = salary[i] + bonus[i];

            totalBonus      += bonus[i];
            totalOldSalary  += salary[i];
            totalNewSalary  += newSalary[i];
        }

        // Step 6: Display results
        System.out.println("\n====================================================================");
        System.out.printf("%-6s %-12s %-18s %-12s %-15s %-12s%n",
                "Emp", "Old Salary", "Years of Service", "Bonus Rate", "Bonus Amount", "New Salary");
        System.out.println("====================================================================");

        for (int i = 0; i < 10; i++) {
            String rate = (yearsOfService[i] > 5) ? "5%" : "2%";
            System.out.printf("%-6d %-12.2f %-18.1f %-12s %-15.2f %-12.2f%n",
                    (i + 1), salary[i], yearsOfService[i], rate, bonus[i], newSalary[i]);
        }

        System.out.println("====================================================================");
        System.out.printf("%-6s %-12.2f %-18s %-12s %-15.2f %-12.2f%n",
                "TOTAL", totalOldSalary, "", "", totalBonus, totalNewSalary);
        System.out.println("====================================================================");

        System.out.println("\n===== Summary =====");
        System.out.printf("Total Old Salary Payout : %.2f%n", totalOldSalary);
        System.out.printf("Total Bonus Payout      : %.2f%n", totalBonus);
        System.out.printf("Total New Salary Payout : %.2f%n", totalNewSalary);

        scanner.close();
    }
}