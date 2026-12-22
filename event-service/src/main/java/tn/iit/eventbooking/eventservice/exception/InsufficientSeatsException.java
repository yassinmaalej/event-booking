
package tn.iit.eventbooking.eventservice.exception;

public class InsufficientSeatsException extends RuntimeException {

    public InsufficientSeatsException() {
        super("Not enough available seats for this event");
    }
}
