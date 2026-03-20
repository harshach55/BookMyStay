/**
 * =====================================================
 * MAIN CLASS - UseCase3InventorySetup
 * =====================================================
 *
 * Use Case 3: Centralized Room Inventory Management
 */

public class UseCase3InventorySetup {

    public static void main(String[] args) {

        System.out.println("Hotel Room Inventory System\n");

        // Create room objects (from UC2)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Create inventory
        RoomInventory inventory = new RoomInventory();

        // Display Single Room
        System.out.println("Single Room:");
        single.display();
        System.out.println("Available: " + inventory.getAvailability("Single") + "\n");

        // Display Double Room
        System.out.println("Double Room:");
        doubleRoom.display();
        System.out.println("Available: " + inventory.getAvailability("Double") + "\n");

        // Display Suite Room
        System.out.println("Suite Room:");
        suite.display();
        System.out.println("Available: " + inventory.getAvailability("Suite"));
    }
}