
public class FaultTicket implements Comparable<FaultTicket> {

    private static int nextTicketNo = 1;

    private int ticketNo;
    private String neighborhood;
    private String description;
    private int priority;

    public FaultTicket(String neighborhood, String description, int priority) {

        if (priority < 1 || priority > 3) {
            throw new IllegalArgumentException("Oncelik 1 ile 3 arasinda olmalidir.");
        }

        this.ticketNo = nextTicketNo++;
        this.neighborhood = neighborhood;
        this.description = description;
        this.priority = priority;
    }

    public int getTicketNo() {
        return ticketNo;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(FaultTicket other) {

        if (this.priority != other.priority) {
            return Integer.compare(this.priority, other.priority);
        }

        return Integer.compare(this.ticketNo, other.ticketNo);
    }

    @Override
    public String toString() {

        String priorityLabel;

        switch (priority) {
            case 1:
                priorityLabel = "[ACIL]";
                break;
            case 2:
                priorityLabel = "[YUKSEK]";
                break;
            default:
                priorityLabel = "[NORMAL]";
        }

        return "#" + ticketNo + " " + priorityLabel + " "
                + neighborhood + " - " + description;
    }
}

