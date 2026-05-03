package cupOJava;
import java.util.Scanner;

// Aggregate validation functions into a single class
public class Validation {
	
	//Prompt user for input, validate response is an integer, return the value
	public static int getValidInt(Scanner input, String prompt) {
		System.out.print(prompt);
		
		while (!input.hasNextInt()) {
			System.out.print("Invalid input. Enter a whole number: ");
			input.next();
		}
		
		int value = input.nextInt();
		input.nextLine();
		
		return value;
	}
	
	//Get user input, validate response is a double
	public static double getValidDouble(Scanner input, String prompt) {
		System.out.print(prompt);
		while (!input.hasNextDouble()) {
			System.out.print("Invalid input. Enter a dollar amount: ");
			input.next();
		}
		
		double value = input.nextDouble();
		input.nextLine();
		
		return value;
	}
	
	// Prompt user for input, validate response is not empty, return the string
	public static String getValidString(Scanner input, String prompt) {
		System.out.print(prompt);
		
		String value = input.nextLine();
		
		while (value == null || value.isEmpty()) {
			System.out.println("Cannot be blank.");
			value = input.nextLine();
		}
		
		return value;
	}
	
	// Prompt the user for input with menu choices, validate response is an integer, between the min, max menu choices, and return the choice
	public static int getValidMenuChoices(Scanner input, String prompt, int min, int max) {
		int choice = getValidInt(input, prompt);
		
		while (choice < min || choice > max) {
			System.out.print("Invalid Choice. Enter a number between " + min + " and " + max);
			choice = getValidInt(input, "");
		}
		
		return choice;
	}
	
	// Prompt the user for an input, validate the response is a double and positive, return the double
	public static double getPositiveDouble(Scanner input, String prompt) {
		double value = getValidDouble(input, prompt);
		
		while (value <=0) {
			value = getValidDouble(input, "Enter an amount greater than 0.");
		}
		return value;
	}
	

}
