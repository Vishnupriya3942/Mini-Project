package consoleproject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BillCalculator calculator = new BillCalculator();
        boolean again = true;

        while (again) {
            System.out.println("\n=== ELECTRICITY BILL GENERATOR ===");
            System.out.print("Enter total units consumed: ");
            double units = sc.nextDouble();

            Bill bill = calculator.generateBill(units);
            bill.printBillSummary();

            System.out.print("\nDo you want to generate another bill? (yes/no): ");
            String choice = sc.next();
            again = choice.equalsIgnoreCase("yes");
        }

        System.out.println("\nThank you for using the Electricity Bill Generator!");
        sc.close();
    }
}