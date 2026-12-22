
package tn.iit.eventbooking.bookingservice.dto;

import tn.iit.eventbooking.bookingservice.entity.Booking;

import java.time.LocalDateTime;

public class BookingMapper {

    private BookingMapper() {
    }

    public static Booking toEntity(BookingRequest request) {
        Booking booking = new Booking();

        booking.setUserId(request.getUserId());
        booking.setEventId(request.getEventId());
        booking.setNumberOfSeats(request.getNumberOfSeats());
        booking.setBookingDate(LocalDateTime.now());

        return booking;
    }

    public static BookingResponse toResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUserId(),
                booking.getEventId(),
                booking.getNumberOfSeats(),
                booking.getBookingDate()
        );
    }
}
