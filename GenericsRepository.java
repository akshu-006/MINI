package Module3;


	import java.util.ArrayList;
	import java.util.List;

	/**
	 * Generic class to manage any type of objects (Book, Member, Transaction, etc.)
	 */
	public class GenericsRepository<T> {
	    private List<T> items = new ArrayList<>();

	    // Add an item
	    public void add(T item) {
	        items.add(item);
	    }

	    // Remove an item
	    public void remove(T item) {
	        items.remove(item);
	    }

	    // Get all items
	    public List<T> getAll() {
	        return items;
	    }

	    // Display all items
	    public void displayAll() {
	        for (T item : items) {
	            System.out.println(item);
	        }
	    }
	}

