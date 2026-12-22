
package tn.iit.eventbooking.bookingservice.exception;

public class InvalidUserException extends RuntimeException {

    public InvalidUserException(Long userId) {
        super("User does not exist with ID: " + userId);
    }
}
