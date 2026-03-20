import java.util.Map;

/**
 * =====================================================
 * CLASS - RoomSearchService
 * =====================================================
 *
 * Use Case 4: Room Search & Availability Check
 */
public class RoomSearchService {

    /**
     * Displays available rooms (read-only)
     */
    public void searchAvailableRooms(
            RoomInventory inventory,
            Room singleRoom,
            Room doubleRoom,
            Room suiteRoom) {

        Map<String, Integer> availability = inventory.getRoomAvailability();

        System.out.println("Room Search\n");

        // Single Room
        if (availability.get("Single") > 0) {
            System.out.println("Single Room:");
            singleRoom.display();
            System.out.println("Available: " + availability.get("Single") + "\n");
        }

        // Double Room
        if (availability.get("Double") > 0) {
            System.out.println("Double Room:");
            doubleRoom.display();
            System.out.println("Available: " + availability.get("Double") + "\n");
        }

        // Suite Room
        if (availability.get("Suite") > 0) {
            System.out.println("Suite Room:");
            suiteRoom.display();
            System.out.println("Available: " + availability.get("Suite"));
        }
    }
}