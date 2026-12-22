
package tn.iit.eventbooking.bookingservice.service;

import feign.FeignException;

import tn.iit.eventbooking.bookingservice.client.EventClient;
import tn.iit.eventbooking.bookingservice.client.UserClient;
import tn.iit.eventbooking.bookingservice.dto.BookingMapper;
import tn.iit.eventbooking.bookingservice.dto.BookingRequest;
import tn.iit.eventbooking.bookingservice.dto.BookingResponse;
import tn.iit.eventbooking.bookingservice.entity.Booking;
import tn.iit.eventbooking.bookingservice.exception.BookingNotFoundException;
import tn.iit.eventbooking.bookingservice.exception.InvalidEventException;
import tn.iit.eventbooking.bookingservice.exception.InvalidUserException;
import tn.iit.eventbooking.bookingservice.exception.ServiceUnavailableException;
import tn.iit.eventbooking.bookingservice.repository.BookingRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserClient userClient;
    private final EventClient eventClient;

    public BookingService(
            BookingRepository bookingRepository,
            UserClient userClient,
            EventClient eventClient) {

        this.bookingRepository = bookingRepository;
        this.userClient = userClient;
        this.eventClient = eventClient;
    }

    public BookingResponse createBooking(BookingRequest request) {

        // 1. Check that the user exists
        try {
            userClient.getUserById(request.getUserId());
        } catch (FeignException.NotFound exception) {
            throw new InvalidUserException(request.getUserId());
        } catch (FeignException exception) {
            throw new ServiceUnavailableException("User Service");
        }

        // 2. Check that the event exists
        try {
            eventClient.getEventById(request.getEventId());
        } catch (FeignException.NotFound exception) {
            throw new InvalidEventException(request.getEventId());
        } catch (FeignException exception) {
            throw new ServiceUnavailableException("Event Service");
        }

        // 3. Reserve seats in Event Service
        try {
            eventClient.reserveSeats(
                    request.getEventId(),
                    request.getNumberOfSeats()
            );
        } catch (FeignException.Conflict exception) {
            throw exception;
        } catch (FeignException.NotFound exception) {
            throw new InvalidEventException(request.getEventId());
        } catch (FeignException exception) {
            throw new ServiceUnavailableException("Event Service");
        }

        // 4. Save the booking locally
        Booking booking = BookingMapper.toEntity(request);

        Booking savedBooking = bookingRepository.save(booking);

        return BookingMapper.toResponse(savedBooking);
    }

    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toResponse)
                .toList();
    }

    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        return BookingMapper.toResponse(booking);
    }

    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        bookingRepository.delete(booking);
    }
}
