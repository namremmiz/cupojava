package cupOJava;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Queue;

// 
public class selectCoffeeShop {
	// Select coffee shop function - iterate thought hte list of coffe shops
	// validate the choice with the validation function
	// Returns the users choice from the list
	public static CoffeeShop funct(Scanner input, Queue<CoffeeShop> shops) {
		ArrayList<CoffeeShop> shopList = new ArrayList<>(shops);
		
		for (int i=0; i<shopList.size(); i++) {
			System.out.println((i+1) + ". " + shopList.get(i).getName());
		}
		
		int choice = Validation.getValidMenuChoices(input, "Choose a coffee shop: ", 1, shopList.size());
		
		return shopList.get(choice-1);
	}
	
	
}
