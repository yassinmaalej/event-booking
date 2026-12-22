
package tn.iit.eventbooking.bookingservice.dto;

import java.time.LocalDateTime;

public class BookingResponse {

    private Long id;
    private Long userId;
    private Long eventId;
    private Integer numberOfSeats;
    private LocalDateTime bookingDate;

    public BookingResponse() {
    }

    public BookingResponse(
            Long id,
            Long userId,
            Long eventId,
            Integer numberOfSeats,
            LocalDateTime bookingDate) {

        this.id = id;
        this.userId = userId;
        this.eventId = eventId;
        this.numberOfSeats = numberOfSeats;
        this.bookingDate = bookingDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public Integer getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(Integer numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }
}
