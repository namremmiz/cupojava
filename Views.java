package cupOJava;

// Manage the application views and menus
public class Views {
	
	public static void displayMainMenu(String name, double balance) {
		System.out.println("\n========================");
		System.out.println("Cup O Java Main Menu");
		System.out.println("\n========================");
		System.out.println("Welcome, " + name + "! Your account balance is: $" + String.format("%.2f", balance));
		System.out.println("1. View Profile");
		System.out.println("2. Add Funds");
		System.out.println("3. Place an Order");
		System.out.println("4. View Recent Orders");
		System.out.println("5. View Favorites");
		System.out.println("6. Exit");
		
	}
	
	public static void displayProfile(Customer customer) {
		System.out.println("\nCustomer Profile");
		System.out.println("--------------------");
		System.out.println("1. Name: " + customer.getName());
		System.out.println("2. Age: " + customer.getAge());
		System.out.println("3. BirthMonth: " + customer.getBirthday());
		System.out.println("4. Preferences: " + customer.getCoffeePreferences());
		System.out.printf("5. Account Balance: $%.2f%n", customer.getAccountBalance());
	}
}
