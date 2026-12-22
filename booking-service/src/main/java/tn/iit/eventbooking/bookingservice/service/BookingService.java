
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

        System.out.println("========== CREATE BOOKING REACHED ==========");

        // 1. Check user
        try {
            System.out.println("========== CALLING USER SERVICE ==========");
            userClient.getUserById(request.getUserId());
            System.out.println("========== USER SERVICE RESPONSE RECEIVED ==========");

        } catch (FeignException.NotFound e) {
            throw new InvalidUserException(request.getUserId());

        } catch (FeignException e) {
            System.err.println("========== USER SERVICE ERROR ==========");
            e.printStackTrace();
            throw new ServiceUnavailableException("User Service");
        }

        // 2. Check event
        try {
            System.out.println("========== CALLING EVENT SERVICE ==========");
            eventClient.getEventById(request.getEventId());
            System.out.println("========== EVENT SERVICE RESPONSE RECEIVED ==========");

        } catch (FeignException.NotFound e) {
            throw new InvalidEventException(request.getEventId());

        } catch (FeignException e) {
            System.err.println("========== EVENT SERVICE ERROR ==========");
            e.printStackTrace();
            throw new ServiceUnavailableException("Event Service");
        }

        // 3. Reserve seats
        try {
            System.out.println("========== CALLING SEAT RESERVATION ==========");

            eventClient.reserveSeats(
                    request.getEventId(),
                    request.getNumberOfSeats()
            );

            System.out.println("========== SEATS RESERVED SUCCESSFULLY ==========");

        } catch (FeignException.Conflict e) {
            e.printStackTrace();
            throw e;

        } catch (FeignException.NotFound e) {
            throw new InvalidEventException(request.getEventId());

        } catch (FeignException e) {
            System.err.println("========== SEAT RESERVATION ERROR ==========");
            e.printStackTrace();
            throw new ServiceUnavailableException("Event Service");
        }

        // 4. Save booking
        Booking booking = BookingMapper.toEntity(request);
        Booking savedBooking = bookingRepository.save(booking);

        System.out.println("========== BOOKING SAVED ==========");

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
