/**
 * =====================================================
 * MAIN CLASS - UseCase8BookingHistoryReport
 * =====================================================
 *
 * Use Case 8: Booking History & Reporting
 */

public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("Booking History and Reporting\n");

        // Create history
        BookingHistory history = new BookingHistory();

        // Add confirmed bookings (simulate UC6 output)
        history.addReservation(new Reservation("Abhi", "Single"));
        history.addReservation(new Reservation("Subha", "Double"));
        history.addReservation(new Reservation("Vannathi", "Suite"));

        // Generate report
        BookingReportService reportService = new BookingReportService();
        reportService.generateReport(history);
    }
}