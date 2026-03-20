import java.util.HashMap;
import java.util.Map;

public class RoomInventory {

    private Map<String, Integer> availability;

    public RoomInventory() {
        availability = new HashMap<>();

        availability.put("Single", 5);
        availability.put("Double", 3);
        availability.put("Suite", 2);
    }

    // ✅ ADD THIS METHOD
    public Map<String, Integer> getRoomAvailability() {
        return availability;
    }

    public int getAvailability(String roomType) {
        return availability.get(roomType);
    }

    public void updateAvailability(String roomType, int count) {
        availability.put(roomType, count);
    }
}