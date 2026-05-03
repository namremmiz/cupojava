package cupOJava;

import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

public class PlaceOrder {
	
	public static void go(Scanner input, Customer customer, Queue<CoffeeShop> nearbyShops) {
		CoffeeShop selectShop = selectCoffeeShop.funct(input, nearbyShops); 
		
		System.out.println(selectShop.getName());
		System.out.println(selectShop.getHoops());
		
		Order order = new Order(customer, selectShop);
		
		boolean ordering = true;
		
		while (ordering) {
			System.out.println("\n Menu: ");
			ArrayList<MenuItem> menu = selectShop.getMenu();
			
			for (int i=0; i<menu.size(); i++) {
				System.out.println((i+1) + ". " + menu.get(i));
			}
			System.out.println("0. Checkout");
			
			int itemChoice = Validation.getValidMenuChoices(input, "Add an Item to your order", 0, menu.size());
			if (itemChoice == 0) {
				ordering = false;
			} else {
			    MenuItem selectedItem = menu.get(itemChoice - 1);
			    order.addItem(selectedItem);
			    System.out.println(selectedItem.getName() + " added to your order.");

			    int favoriteChoice = Validation.getValidMenuChoices(input, "Add this item to favorites? 0-Yes | 1-No: ", 0, 1);

			    if (favoriteChoice == 0) {
			        int rank = Validation.getValidInt(input, "Enter favorite rank number: ");

			        while (rank <= 0) {
			            rank = Validation.getValidInt(input, "Rank must be greater than 0. Try again: ");
			        }

			        customer.getFavoriteList().addFavorite(new favoriteItem(selectedItem, rank));
			        customer.getFavoriteList().bubbleSortFavorites();

			        System.out.println(selectedItem.getName() + " added to favorites.");
			    }
			}
		
		}
		
		if (order.getOrdered().isEmpty()){
			System.out.println("Cart is Empty. Goodbye");
			return;
		}
		
		order.displayOrder();
		System.out.println();
		
		int complete = Validation.getValidMenuChoices(input, "Checkout? 0-Yes | 1-No", 0, 1);
		
		if (complete==1) {
			System.out.println("Goodbye");
			return;
		}
		
		if (customer.removeFunds(order.getOrderTotal())) {
			order.setOrderStatus("Placed");
			customer.getRecentOrders().push(order);
			
			System.out.println("Order placed");
			System.out.printf("Remaining Balance: $%.2f%n", customer.getAccountBalance());
		} else {
			order.setOrderStatus("Failed - insufficient funds");
			System.out.println("Order failed. Please add funds.");
		}
	}

}
