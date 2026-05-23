import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Shipment {
    private final int id;
    private String currentStatus;
    private final List<String> history;

    public Shipment(int id, String initialStatus) {
        this.id = id;
        this.currentStatus = initialStatus;
        this.history = new ArrayList<>();
        this.history.add(initialStatus);
    }

    public int getId() {
        return id;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void updateStatus(String status) {
        this.currentStatus = status;
        this.history.add(status);
    }

    public void rollbackTo(String previousStatus) {
        this.currentStatus = previousStatus;
        this.history.add("ROLLBACK_TO_" + previousStatus);
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    @Override
    public String toString() {
        return "Shipment{id=" + id
                + ", currentStatus='" + currentStatus + '\''
                + ", history=" + history
                + '}';
    }
}
