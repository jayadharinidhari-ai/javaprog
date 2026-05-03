import java.util.*;

// Custom Checked Exception
class ItemUnavailableException extends Exception {
    public ItemUnavailableException(String message) {
        super(message);
    }
}

// Abstract Base Class
abstract class LibraryItem {
    String title;
    boolean isCheckedOut = false;

    public LibraryItem(String title) {
        this.title = title;
    }

    public abstract void displayType();
}

// Book Class
class Book extends LibraryItem {
    public Book(String title) {
        super(title);
    }

    public void displayType() {
        System.out.println("Book: " + title);
    }
}

// Magazine Class
class Magazine extends LibraryItem {
    public Magazine(String title) {
        super(title);
    }

    public void displayType() {
        System.out.println("Magazine: " + title);
    }
}

// Main System
public class coll{
    public static void main(String[] args) {
        List<LibraryItem> inventory = new ArrayList<>();
        Map<String, LibraryItem> borrowedItems = new HashMap<>();

        inventory.add(new Book("Java Basics"));
        inventory.add(new Magazine("Tech Monthly"));

        try {
            borrowItem("Alice", "Java Basics", inventory, borrowedItems);
            borrowItem("Bob", "Java Basics", inventory, borrowedItems); // Exception
        } catch (ItemUnavailableException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void borrowItem(String user, String title,
                                 List<LibraryItem> inventory,
                                 Map<String, LibraryItem> borrowedItems)
            throws ItemUnavailableException {

        for (LibraryItem item : inventory) {
            if (item.title.equals(title)) {
                if (item.isCheckedOut) {
                    throw new ItemUnavailableException("Item already checked out!");
                }
                item.isCheckedOut = true;
                borrowedItems.put(user, item);
                System.out.println(user + " borrowed " + title);
                return;
            }
        }
        throw new ItemUnavailableException("Item not found in catalog!");
    }
}