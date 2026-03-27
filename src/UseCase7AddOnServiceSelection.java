/**
 * =====================================================
 * MAIN CLASS - UseCase7AddOnServiceSelection
 * =====================================================
 *
 * Use Case 7: Add-On Service Selection
 */

public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        System.out.println("Add-on Service Selection");

        // Assume reservation already exists
        String reservationId = "Single-1";

        // Create manager
        AddOnServiceManager manager = new AddOnServiceManager();

        // Create services
        AddOnService s1 = new AddOnService("Breakfast", 500);
        AddOnService s2 = new AddOnService("Spa", 1000);

        // Add services
        manager.addService(reservationId, s1);
        manager.addService(reservationId, s2);

        // Calculate total cost
        double totalCost = manager.calculateTotalServiceCost(reservationId);

        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Total Add-On Cost: " + totalCost);
    }
}