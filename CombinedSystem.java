import java.util.*;

// ======================
// Scenario 1: Library
// ======================
class ItemUnavailableException extends Exception {
    public ItemUnavailableException(String msg) {
        super(msg);
    }
}

abstract class LibraryItem {
    String title;
    boolean isCheckedOut = false;

    public LibraryItem(String title) {
        this.title = title;
    }
}

class Book extends LibraryItem {
    public Book(String title) {
        super(title);
    }
}

class Magazine extends LibraryItem {
    public Magazine(String title) {
        super(title);
    }
}

// ======================
// Scenario 2: E-Commerce
// ======================
class OutOfStockException extends RuntimeException {
    public OutOfStockException(String msg) {
        super(msg);
    }
}

abstract class Product {
    String id, name;

    public Product(String id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void processOrder(int qty);
}

class PhysicalProduct extends Product {
    int stock;

    public PhysicalProduct(String id, String name, int stock) {
        super(id, name);
        this.stock = stock;
    }

    void processOrder(int qty) {
        if (stock < qty) {
            throw new OutOfStockException("Not enough stock for " + name);
        }
        stock -= qty;
        System.out.println("Ordered " + name + ", Remaining: " + stock);
    }
}

class DigitalProduct extends Product {
    public DigitalProduct(String id, String name) {
        super(id, name);
    }

    void processOrder(int qty) {
        System.out.println("Ordered digital product: " + name);
    }
}

// ======================
// Scenario 3: Helpdesk
// ======================
class AgentUnavailableException extends RuntimeException {
    public AgentUnavailableException(String msg) {
        super(msg);
    }
}

abstract class SupportTicket {
    String issue;

    public SupportTicket(String issue) {
        this.issue = issue;
    }

    abstract void process(boolean seniorAvailable);
}

class StandardTicket extends SupportTicket {
    public StandardTicket(String issue) {
        super(issue);
    }

    void process(boolean seniorAvailable) {
        System.out.println("Standard Ticket: " + issue);
    }
}

class CriticalTicket extends SupportTicket {
    public CriticalTicket(String issue) {
        super(issue);
    }

    void process(boolean seniorAvailable) {
        if (!seniorAvailable) {
            throw new AgentUnavailableException("No senior agent available!");
        }
        System.out.println("CRITICAL Ticket: " + issue);
    }
}

// ======================
// Main Class
// ======================
public class CombinedSystem {

    public static void main(String[] args) {

        // ===== Scenario 1 =====
        System.out.println("\n--- Library System ---");
        List<LibraryItem> inventory = new ArrayList<>();
        Map<String, LibraryItem> borrowed = new HashMap<>();

        inventory.add(new Book("Java"));
        inventory.add(new Magazine("Tech"));

        try {
            borrow("Alice", "Java", inventory, borrowed);
            borrow("Bob", "Java", inventory, borrowed); // Exception
        } catch (ItemUnavailableException e) {
            System.out.println(e.getMessage());
        }

        // ===== Scenario 2 =====
        System.out.println("\n--- E-Commerce ---");
        Map<String, Product> catalog = new HashMap<>();

        catalog.put("P1", new PhysicalProduct("P1", "Laptop", 5));
        catalog.put("P2", new DigitalProduct("P2", "Ebook"));

        try {
            order("P1", 3, catalog);
            order("P1", 5, catalog); // Exception
        } catch (OutOfStockException e) {
            System.out.println(e.getMessage());
        }

        // ===== Scenario 3 =====
        System.out.println("\n--- Helpdesk ---");
        List<SupportTicket> tickets = new ArrayList<>();

        tickets.add(new StandardTicket("Password reset"));
        tickets.add(0, new CriticalTicket("Server crash"));

        boolean seniorAvailable = false;

        for (SupportTicket t : tickets) {
            try {
                t.process(seniorAvailable);
            } catch (AgentUnavailableException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // ===== Library Method =====
    static void borrow(String user, String title,
                       List<LibraryItem> inventory,
                       Map<String, LibraryItem> borrowed)
            throws ItemUnavailableException {

        for (LibraryItem item : inventory) {
            if (item.title.equals(title)) {
                if (item.isCheckedOut) {
                    throw new ItemUnavailableException("Item already borrowed!");
                }
                item.isCheckedOut = true;
                borrowed.put(user, item);
                System.out.println(user + " borrowed " + title);
                return;
            }
        }
        throw new ItemUnavailableException("Item not found!");
    }

    // ===== Order Method =====
    static void order(String id, int qty, Map<String, Product> catalog) {
        Product p = catalog.get(id);
        if (p != null) {
            p.processOrder(qty);
        } else {
            System.out.println("Product not found!");
        }
    }
}