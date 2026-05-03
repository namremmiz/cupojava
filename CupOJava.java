package cupOJava;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CupOJava {
	
	public static void main(String[] args) {
		
		// Instantiate Scanner for user input
		Scanner input = new Scanner(System.in);
		
		// Load the shops programmed into the app into a queue
		Queue<CoffeeShop> nearbyShops = loadShops();
		
		System.out.println("Cup O Java Coffee\n\n");
		
		//Get User info
		String name = Validation.getValidString(input, "Enter your name: ");
		int age = Validation.getValidInt(input, "Enter your age: ");
		String birthday = Validation.getValidString(input, "Enter your birth month: ");
		String preferences = "None";
		
		//Build Customer object with user info
		Customer customer = new Customer(name, age, birthday, preferences);
		
		// Start application interface
		boolean running = true;
		
		while (running) {
			
			// Main Menu Prompt - what does the user want to do
			Views.displayMainMenu(customer.getName(), customer.getAccountBalance());
			
			int choice = Validation.getValidMenuChoices(input, "Select an option", 1, 6);
			
			switch (choice) {
			case 1:
				Views.displayProfile(customer);
				break;
			case 2:
				double amount = Validation.getPositiveDouble(input, "Enter amount to add: ");
				customer.addFunds(amount);
				break;
			case 3:
				PlaceOrder.go(input, customer, nearbyShops);
				break;
			case 4:
				customer.getRecentOrders().display();
				break;
			case 5: 
				customer.getFavoriteList().displayFavorites(); 
				break;
			case 6:
				running = false;
				System.out.println("Thanks for using Cup o Java!");
				break;
				
			}
		}
		input.close();
	}
	
// Shops loaded into app for customer interactions
	public static Queue<CoffeeShop> loadShops() {
		
		//Create queue of coffee shops nearby
		Queue<CoffeeShop> shops = new LinkedList<>();
		
		//Create list of menu items at shop
		ArrayList<MenuItem> caribouMenu = new ArrayList<>();
		//Add menu items to list
		caribouMenu.add(new MenuItem("Black", "Plain & simple", 2.50));
		caribouMenu.add(new MenuItem("Cold Brew", "Refreshing on a hot day", 3.50));
		caribouMenu.add(new MenuItem("Americano", "Does anyone know what it is?", 6.00));
		
		ArrayList<MenuItem> sbMenu = new ArrayList<>();
		sbMenu.add(new MenuItem("Grande Latte", "Ohhlala", 7.00));
		sbMenu.add(new MenuItem("Tall mochachino", "Sugar in a cup", 8.00));
		sbMenu.add(new MenuItem("Banana Bread", "Now were talking", 2.50));
		
		ArrayList<MenuItem> scootMenu = new ArrayList<>();
		scootMenu.add(new MenuItem("Cold Brew", "Yum", 6.00));
		scootMenu.add(new MenuItem("Black Coffee", "Not for the weak", 4.00));
		scootMenu.add(new MenuItem("Espresso", "Let's get jittery", 9.00));
		
		// add shops to the nearby shops queue
		shops.add(new CoffeeShop("Caribou", "5:00am-1pm", "123 Wallaby Way", caribouMenu));
		shops.add(new CoffeeShop("Starbucks", "4:30am-8pm", "Everywhere", sbMenu));
		shops.add(new CoffeeShop("Scooters", "4:30am-1pm", "67 Main St", scootMenu));

		return shops;
		
	}
}
