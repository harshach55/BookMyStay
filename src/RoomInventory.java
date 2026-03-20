import java.util.HashMap;
import java.util.Map;

/**
 * =====================================================
 * CLASS - RoomInventory
 * =====================================================
 *
 * Centralized inventory using HashMap
 */
public class RoomInventory {

    private Map<String, Integer> availability;

    public RoomInventory() {
        availability = new HashMap<>();

        // Initialize inventory
        availability.put("Single", 5);
        availability.put("Double", 3);
        availability.put("Suite", 2);
    }

    public int getAvailability(String roomType) {
        return availability.get(roomType);
    }

    public void updateAvailability(String roomType, int count) {
        availability.put(roomType, count);
    }

    public void displayInventory() {
        for (String type : availability.keySet()) {
            System.out.println(type + " Rooms Available: " + availability.get(type));
        }
    }
}