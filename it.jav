import java.util.*;

// Unchecked Exception
class AgentUnavailableException extends RuntimeException {
    public AgentUnavailableException(String message) {
        super(message);
    }
}

// Abstract Ticket
abstract class SupportTicket {
    String issue;

    public SupportTicket(String issue) {
        this.issue = issue;
    }

    public abstract void process(boolean seniorAvailable);
}

// Standard Ticket
class StandardTicket extends SupportTicket {
    public StandardTicket(String issue) {
        super(issue);
    }

    public void process(boolean seniorAvailable) {
        System.out.println("Processing standard ticket: " + issue);
    }
}

// Critical Ticket
class CriticalTicket extends SupportTicket {
    public CriticalTicket(String issue) {
        super(issue);
    }

    public void process(boolean seniorAvailable) {
        if (!seniorAvailable) {
            throw new AgentUnavailableException("No senior agents available!");
        }
        System.out.println("Processing CRITICAL ticket: " + issue);
    }
}

// Main System
public class HelpdeskSystem {
    public static void main(String[] args) {
        List<SupportTicket> ticketList = new ArrayList<>();

        // Add tickets
        ticketList.add(new StandardTicket("Password reset"));
        ticketList.add(new StandardTicket("Email issue"));

        // Critical ticket goes to front
        ticketList.add(0, new CriticalTicket("Server crash"));

        boolean seniorAvailable = false;

        for (SupportTicket ticket : ticketList) {
            try {
                ticket.process(seniorAvailable);
            } catch (AgentUnavailableException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}