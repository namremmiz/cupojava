package cupOJava;
import java.util.ArrayList;

// Managers the customer favorites list - add, remove, sort, get favorites
public class customerFavoritesList {
	private ArrayList<favoriteItem> favorites;
	
	// Build the customerFavorites list object
	public customerFavoritesList() {
		favorites = new ArrayList<>();
		
	}
	
	// Add a favorite to the list
	public void addFavorite(favoriteItem item) {
		favorites.add(item);
	}
	
	// Remove a favorite from the list
	public void removeFavorite(favoriteItem item) {
		favorites.remove(item);
	}
	
	// Return the list of favorite items
	public ArrayList<favoriteItem> getFavoriteItems() {
		return favorites;
	}
	
	//Sort the list of items
    public void bubbleSortFavorites() {
        int n = favorites.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (favorites.get(j).getFavoriteRank() > favorites.get(j + 1).getFavoriteRank()) {
                    favoriteItem temp = favorites.get(j);
                    favorites.set(j, favorites.get(j + 1));
                    favorites.set(j + 1, temp);
                }
            }
        }
    }
    
    // Display the list of favorites.
	public void displayFavorites() {
		if (favorites.isEmpty()) {
			System.out.println("No Favorites currently...");
			return;
		}
		
		System.out.println("Favorite Items: ");
		for (favoriteItem item: favorites) {
			System.out.println(item);
		}
	}
}
