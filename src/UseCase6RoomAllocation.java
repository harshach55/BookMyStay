/**
 * =====================================================
 * MAIN CLASS - UseCase6RoomAllocation
 * =====================================================
 *
 * Use Case 6: Reservation Confirmation & Room Allocation
 */

public class UseCase6RoomAllocation {

    public static void main(String[] args) {

        System.out.println("Room Allocation Processing\n");

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Queue (from UC5)
        BookingRequestQueue queue = new BookingRequestQueue();

        // Add requests
        queue.addRequest(new Reservation("Abhi", "Single"));
        queue.addRequest(new Reservation("Subha", "Single"));
        queue.addRequest(new Reservation("Vannathi", "Suite"));

        // Allocation service
        RoomAllocationService allocator = new RoomAllocationService();

        // Process queue
        while (queue.hasPendingRequests()) {

            Reservation r = queue.getNextRequest();

            allocator.allocateRoom(r, inventory);
        }
    }
}