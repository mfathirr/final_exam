public class Main {
    public static void main(String[] args) {
        TrackingSystem trackingSystem = new TrackingSystem();

        Shipment shipment1 = new Shipment(1001, "CREATED");
        Shipment shipment2 = new Shipment(1002, "CREATED");
        Shipment shipment3 = new Shipment(1003, "CREATED");

        trackingSystem.addShipment(shipment1);
        trackingSystem.addShipment(shipment2);
        trackingSystem.addShipment(shipment3);

        trackingSystem.processShipment();
        trackingSystem.processShipment();

        trackingSystem.updateStatus(1001, "PICKED_UP");
        trackingSystem.updateStatus(1001, "IN_TRANSIT");
        trackingSystem.updateStatus(1002, "PICKED_UP");

        trackingSystem.searchShipment(1001);

        trackingSystem.rollbackStatus();
        trackingSystem.searchShipment(1002);

        trackingSystem.searchShipment(9999);
    }
}
