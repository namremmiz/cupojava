package cupOJava;
import java.util.ArrayList;

// Manage the order object 
public class Order {
	private Customer customer;
	private CoffeeShop coffeeShop;
	private ArrayList<MenuItem> ordered;
	private double orderTotal;
	private String orderStatus;
	
	// Create the order object with customer/shop names, list of items ordered, total, and status
	public Order(Customer customer, CoffeeShop coffeeShop) {
		this.customer = customer;
		this.coffeeShop = coffeeShop;
		this.ordered = new ArrayList<>();
		this.orderTotal = 0.0;
		this.orderStatus = "New";
	}
	
	//Getters
	public Customer getCustomer() {
		return customer;
	}
	
	public CoffeeShop getCoffeeShop() {
		return coffeeShop;
	}
	
	public ArrayList<MenuItem> getOrdered() {
		return ordered;
	}
	
	public double getOrderTotal() {
		return orderTotal;
	}
	
	public String getOrderStatus() {
		return orderStatus;
	}
	
	//Set Order status to new if not set, otherwise set to the directed status
	public void setOrderStatus(String orderStatus) {
		if (orderStatus == null || orderStatus.isEmpty()) {
			this.orderStatus = "New";
			
		} else {
			this.orderStatus = orderStatus;
		}
	}
	
	// Add an item to the order, update the total
	public void addItem(MenuItem item) {
		if (item != null) {
			ordered.add(item);
			calculateTotal();
		}
	}
	
	//Remove an item from the order, update hte total
	public void removeItem(MenuItem item) {
		if(item != null) {
			ordered.remove(item);
			calculateTotal();
		}
	}
	
	// Calculate the total of the order by iterating through the items in the order and adding the price
	public void calculateTotal() {
		orderTotal = 0.0;
		
		for (MenuItem item: ordered) {
			orderTotal += item.getPrice();
		}
	}
	
	// Display the order information including customer/shop name, status, items in the order, and the total
	public void displayOrder() {
		System.out.println("Order for: " + customer.getName());
		System.out.println("Coffee Shop: " + coffeeShop.getName());
		System.out.println("Status: " + orderStatus);
		System.out.println("Items: ");
		
		for (MenuItem item: ordered) {
			System.out.println("- "+ item.getName());
		}
		
		System.out.printf("Total: $%.2f%n", orderTotal);
	}
	@Override
	public String toString() {
		return "Order for " + customer.getName() + "\n Coffee Shop: " + coffeeShop.getName() + 
				"\n Status: " + orderStatus + "\n Number of Items" + ordered.size() + String.format("\n Total: $%.2f%n", orderTotal);
	}
}
