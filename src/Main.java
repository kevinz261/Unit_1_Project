import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create a new scanner variable
        Scanner scan = new Scanner(System.in);

        // Print out a header with some information on how to input data
        System.out.println("—------------------------------------------------------");
        System.out.println("| Do not use any symbols while inputting data ($ or %)|");
        System.out.println("—------------------------------------------------------");

        // Prompt the user to input the bill
        System.out.print("Enter your Bill($): ");
        double bill = scan.nextDouble();
        scan.nextLine();

        // Prompt the user to input the tip percentage
        System.out.print("Tip Percent: ");
        int tipPercentage = scan.nextInt();
        scan.nextLine();

        // Prompt the user to input the number of people
        System.out.print("Number of People: ");
        int numberOfPeople = scan.nextInt();
        scan.nextLine();

        // Calculate all the variables for this program
        double tipPercentageAsDecimal = tipPercentage / 100.0;
        double tipAmount = tipPercentageAsDecimal * bill;
        double totalBill = bill + tipAmount;
        double totalBillPerPerson = totalBill / numberOfPeople;
        double tipPerPerson = tipAmount / numberOfPeople;

        // Print the output of the program
        System.out.println("—----------------------");
        System.out.printf("Total Tip Amount: $%.2f", tipAmount);
        System.out.println();
        System.out.printf("Total Bill Cost: $%.2f", totalBill);
        System.out.println();
        System.out.printf("Tip per person: $%.2f", tipPerPerson);
        System.out.println();
        System.out.printf("Total Bill per Person: $%.2f", totalBillPerPerson);
        System.out.println();
        System.out.println("—----------------------");

        // Close the scanner
        scan.close();
    }
}