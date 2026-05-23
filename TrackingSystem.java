import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class TrackingSystem {
    private final Queue<Shipment> shipmentQueue;
    private final Deque<StatusChange> rollbackStack;
    private final Map<Integer, Shipment> shipmentMap;

    public TrackingSystem() {
        this.shipmentQueue = new ArrayDeque<>();
        this.rollbackStack = new ArrayDeque<>();
        this.shipmentMap = new HashMap<>();
    }

    public void addShipment(Shipment shipment) {
        shipmentQueue.offer(shipment);
        shipmentMap.put(shipment.getId(), shipment);
    }

    public void updateStatus(int id, String status) {
        Shipment shipment = shipmentMap.get(id);

        if (shipment == null) {
            System.out.println("Shipment dengan id " + id + " tidak ditemukan.");
            return;
        }

        rollbackStack.push(new StatusChange(id, shipment.getCurrentStatus(), status));
        shipment.updateStatus(status);
        System.out.println("Status shipment " + id + " diubah menjadi " + status + ".");
    }

    public void rollbackStatus() {
        if (rollbackStack.isEmpty()) {
            System.out.println("Tidak ada status yang bisa di-rollback.");
            return;
        }

        StatusChange lastChange = rollbackStack.pop();
        Shipment shipment = shipmentMap.get(lastChange.shipmentId);

        if (shipment == null) {
            System.out.println("Shipment untuk rollback tidak ditemukan.");
            return;
        }

        shipment.rollbackTo(lastChange.previousStatus);
        System.out.println("Rollback shipment " + lastChange.shipmentId
                + " dari " + lastChange.newStatus
                + " ke " + lastChange.previousStatus + ".");
    }

    public Shipment processShipment() {
        Shipment shipment = shipmentQueue.poll();

        if (shipment == null) {
            System.out.println("Tidak ada shipment dalam antrian.");
            return null;
        }

        System.out.println("Memproses shipment: " + shipment);
        return shipment;
    }

    public Shipment searchShipment(int id) {
        Shipment shipment = shipmentMap.get(id);

        if (shipment == null) {
            System.out.println("Shipment dengan id " + id + " tidak ditemukan.");
        } else {
            System.out.println("Shipment ditemukan: " + shipment);
        }

        return shipment;
    }

    private static class StatusChange {
        private final int shipmentId;
        private final String previousStatus;
        private final String newStatus;

        private StatusChange(int shipmentId, String previousStatus, String newStatus) {
            this.shipmentId = shipmentId;
            this.previousStatus = previousStatus;
            this.newStatus = newStatus;
        }
    }
}
