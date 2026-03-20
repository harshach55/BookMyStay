/**
 * =====================================================
 * MAIN CLASS - UseCase4RoomSearch
 * =====================================================
 *
 * Use Case 4: Room Search & Availability Check
 */

public class UseCase4RoomSearch {

    public static void main(String[] args) {

        // Room objects (from UC2)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Inventory (from UC3)
        RoomInventory inventory = new RoomInventory();

        // Search Service
        RoomSearchService searchService = new RoomSearchService();

        // Perform search
        searchService.searchAvailableRooms(
                inventory,
                single,
                doubleRoom,
                suite
        );
    }
}