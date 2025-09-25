import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("—------------------------------------------------------");
        System.out.println("| Do not use any symbols while inputting data ($ or %)|");
        System.out.println("—------------------------------------------------------");
        
        System.out.print("Enter your Bill($): ");
        double bill = scan.nextDouble();
        scan.nextLine();
        
        System.out.print("Tip Percent: ");
        int tipPercentage = scan.nextInt();
        scan.nextLine();
        
        System.out.print("Number of People: ");
        int numberOfPeople = scan.nextInt();
        scan.nextLine();

        double tipPercentageAsDecimal = tipPercentage / 100.0;
        double tipAmount = tipPercentageAsDecimal * bill;
        double totalBill = bill + tipAmount;
        double totalBillPerPerson = totalBill / numberOfPeople;
        double tipPerPerson = tipAmount / numberOfPeople;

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

        scan.close();
    }
}