
package tn.iit.eventbooking.eventservice.exception;

public class InvalidSeatCountException extends RuntimeException {

    public InvalidSeatCountException() {
        super("Number of seats must be greater than zero");
    }
}
