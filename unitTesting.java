package cupOJava;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class unitTesting {
	
	@Test
	public void addFundsIncreaseBalance() {
		Customer customer = new Customer("Austin", 30, "September", "Cold Brew");
		
		customer.addFunds(10.00);
		
		assertEquals(30.00, customer.getAccountBalance(), 0.001);
	}
	
	@Test
	public void removeFundsReduceBalanceWhenSuccess() {
		Customer customer = new Customer("Austin", 30, "September", "Cold Brew");
		
		boolean result = customer.removeFunds(5.00);
		assertTrue(result);
		assertEquals(15.00, customer.getAccountBalance(), 0.001);
	}
	
	@Test
	public void removeFundsNoActionOnFail() {
		Customer customer = new Customer("Austin", 30, "September", "Cold Brew");
		
		boolean result = customer.removeFunds(60.00);
		
		assertFalse(result);
		assertEquals(20, customer.getAccountBalance(), 0.001);
		
	}
	
	@Test
	public void orderTotalFromMenuItems() {
		Customer customer = new Customer("Austin", 30, "September", "Cold Brew");
		
		ArrayList<MenuItem> menu = new ArrayList<>();
		CoffeeShop shop = new CoffeeShop("Test Shop", "Open", "LegoWorld", menu);
		
		MenuItem coffee = new MenuItem("Coffee", "Coffee", 1.00);;
		MenuItem bread = new MenuItem("Bread", "Bread", 1.50);
		
		Order order = new Order(customer, shop);
		order.addItem(bread);
		order.addItem(coffee);
		
		assertEquals(2.50, order.getOrderTotal(), 0.001);
		
	}
	
	@Test
	public void recentOrderStackBehavior() {
		Customer customer = new Customer("Austin", 30, "September", "Cold Brew");
        
		ArrayList<MenuItem> menu = new ArrayList<>();
        CoffeeShop shop = new CoffeeShop("Test Shop", "Open", "Test Location", menu);

        Order firstOrder = new Order(customer, shop);
        Order secondOrder = new Order(customer, shop);

        customer.getRecentOrders().push(firstOrder);
        customer.getRecentOrders().push(secondOrder);

        assertSame(secondOrder, customer.getRecentOrders().peek());
	}
	
	@Test
	public void bubbleSortBehavior() {
        customerFavoritesList favorites = new customerFavoritesList();

        MenuItem blackCoffee = new MenuItem("Black Coffee", "Plain coffee", 2.50);
        MenuItem coldBrew = new MenuItem("Cold Brew", "Cold coffee", 3.50);
        MenuItem latte = new MenuItem("Latte", "Espresso and milk", 4.75);

        favorites.addFavorite(new favoriteItem(latte, 3));
        favorites.addFavorite(new favoriteItem(blackCoffee, 1));
        favorites.addFavorite(new favoriteItem(coldBrew, 2));

        favorites.bubbleSortFavorites();

        assertEquals("Black Coffee", favorites.getFavoriteItems().get(0).getMenuItem().getName());
        assertEquals("Cold Brew", favorites.getFavoriteItems().get(1).getMenuItem().getName());
        assertEquals("Latte", favorites.getFavoriteItems().get(2).getMenuItem().getName());
	}
}
