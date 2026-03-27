/**
 * =====================================================
 * CLASS - InvalidBookingException
 * =====================================================
 *
 * Custom exception for invalid booking
 */
public class InvalidBookingException extends Exception {

    public InvalidBookingException(String message) {
        super(message);
    }
}