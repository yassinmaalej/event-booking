
package tn.iit.eventbooking.bookingservice.exception;

public class InvalidEventException extends RuntimeException {

    public InvalidEventException(Long eventId) {
        super("Event does not exist with ID: " + eventId);
    }
}
