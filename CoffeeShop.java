package cupOJava;
import java.util.ArrayList;


// Coffee Shop is responsible for the CoffeeShop objects created during the apps runtime. It stores shop infomation and menu items.
public class CoffeeShop {
	private String name;
	private String hoops;
	private String location;
	private ArrayList<MenuItem> menu;
	
	// Build coffeeshop object
	public CoffeeShop(String name, String hoops, String location, ArrayList<MenuItem> menu) {
		this.name = name;
		this.hoops = hoops;
		this.location = location;
		this.menu = menu;
		 
	}
	
	//Getters 
	public String getName() {
		return name;
	}

	public String getHoops() {
		return hoops;
	}
	
	public String getLocation() {
		return location;
	}
	
	public ArrayList<MenuItem> getMenu(){
		return menu;
	}
	
	// Display menu items for coffeeshop when called
	public void displayMenu() {
		System.out.println("Menu for " + name + ": ");
		for (MenuItem item: menu) {
			System.out.println(item);
		}
	}
	
	// Display coffeeshop details
	public String stringify() {
		return "CoffeeShop: " + name + "\nLocation: " + location + "\nHours: " + hoops;
	}





}
