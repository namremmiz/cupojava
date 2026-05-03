package cupOJava;

public class MenuItem {
	private String name;
	private String description;
	private double price;

	// Create individual menu items for a shops menu
	public MenuItem(String name, String description, double price) {
		this.name = name;
		this.description = description;
		this.price = price;

	
	}
	
	// Getters
	public String getName() {
		return this.name;
	}
	
	public double getPrice() {
		return this.price;
	}
	
	//Display menu item with price
	@Override
	public String toString() {
		return name + " - $" + String.format("%.2f", price);
	}
	
	
	
	
}
