package cupOJava;


public class favoriteItem {
	private MenuItem menuItem;
	private int favoriteRank;
	
	// Create favorite item object	
	public favoriteItem(MenuItem menuItem, int favoriteRank) {
		this.menuItem = menuItem;
		this.favoriteRank = favoriteRank;
	}
	
	//Getters
	public MenuItem getMenuItem() {
		return menuItem;
	}
	
	public int getFavoriteRank() {
		return this.favoriteRank;
	}
	
	//Display rank and favorite/menu item
	@Override
	public String toString() {
		return favoriteRank + ". " + menuItem.toString();
	}
}
