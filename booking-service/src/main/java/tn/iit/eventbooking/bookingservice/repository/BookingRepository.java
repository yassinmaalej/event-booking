
package tn.iit.eventbooking.bookingservice.repository;

import tn.iit.eventbooking.bookingservice.entity.Booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByEventId(Long eventId);
}
