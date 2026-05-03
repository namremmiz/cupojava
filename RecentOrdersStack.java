package cupOJava;
import java.util.Stack;

// Manages the stack of recent orders
public class RecentOrdersStack {
	
	// Create a stack object
	private Stack<Order> orders = new Stack<>();
	
	// Push the order to the stack
	public void push(Order order) {
		orders.push(order);
	}
	
	// Peek the order at the top of the stack, if not empty
	public Order peek() {
		return orders.isEmpty() ? null : orders.peek();
	}
	// display the orders by iterating through the list
	public void display() {
		for (int i = orders.size() - 1; i>=0; i--) {
			System.out.println(orders.get(i));
		}
	}
}
