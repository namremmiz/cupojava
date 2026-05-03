package cupOJava;
import java.util.ArrayList;
import java.util.Stack;


// Customer builds the customer object once the user has entered their details.
public class Customer {
	
	private String name;
	private int age;
	private String birthday;
	private String coffeePreferences;
	
	private RecentOrdersStack recentOrders;
	private customerFavoritesList favorites;
	
	private double accountBalance;
	private CoffeeShop favoriteCoffeeShop;
	
	
	//Constructor - build the customer profile object
	public Customer(String name, int age, String birthday, String coffeePreferences) {
		this.name = name;
		this.age = age;
		this.birthday = birthday;
		this.coffeePreferences = coffeePreferences;
		
		this.recentOrders = new RecentOrdersStack();
		this.favorites = new customerFavoritesList();
		this.accountBalance = 20.00;
		
	}
	// Getters - get the information associated with the customer profile
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getBirthday() {
		return birthday;
	}
	
	public String getCoffeePreferences() {
		return coffeePreferences;
	}
	
	public RecentOrdersStack getRecentOrders() {
		return recentOrders;
	}
	
	public customerFavoritesList getFavoriteList() {
		return favorites;
	}
	
	public double getAccountBalance() {
		return accountBalance;
	}
	
	// Add funds to the account balance if the amount added is greater than 0
	public void addFunds(double amount) {
		if (amount <= 0) {
			System.out.println("Transaction must be greater than $0");
			return;
		}
		
		accountBalance += amount;
		System.out.printf("Added $%.2f. New Balance: $%.2f%n", amount, accountBalance);
	}
	
	// Remove funds from the account balance if the amount is greater than 0 and the account has sufficient funds
	public boolean removeFunds(double amount) {
		if (amount <= 0) {
			System.out.println("Must be greater than $0");
			return false;
		}
		if (accountBalance < amount) {
			System.out.println("Insufficient Funds");
			return false;
		}
		
		accountBalance -= amount;
		return true;
	}
}


