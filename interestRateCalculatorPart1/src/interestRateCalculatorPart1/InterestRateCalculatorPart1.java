//Brittany Romero, CIS406, Lab Submission: Interest Rate Calculator

package interestRateCalculatorPart1;

import java.util.Scanner;

public class InterestRateCalculatorPart1 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String choice = "y";
		
		while (!choice.equalsIgnoreCase("n")) {
			
			System.out.print("Enter the loan amount: ");
			double loanAmount = scanner.nextDouble();
			
			System.out.print("Enter the interest rate as a whole number (e.g., 5 for 5%): ");
			double rateInput = scanner.nextDouble();
			double interestRateDecimal = rateInput / 100.0;
			
			double interestAmount = calculateInterest(loanAmount, interestRateDecimal);
			
			System.out.println("\n--- Loan Summary ---");
			System.out.printf("Loan Amount: $%,.2f\n", loanAmount);
			System.out.printf("Interest Rate: %.2f%% (%f)\n", rateInput, interestRateDecimal);
			System.out.printf("Interest Amount: $%,.2f\n", interestAmount);
			System.out.println("-------------------\n");
			
			System.out.print("Do you want to calculate another loan? (y/n): ");
			choice = scanner.next();
		}
		
		System.out.println("Program exited. Goodbye!");
		scanner.close();
	
	}
	
	public static double calculateInterest(double loan, double rate) {
		return loan * rate;

	}

}
