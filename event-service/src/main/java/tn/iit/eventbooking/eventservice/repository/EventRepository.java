
package tn.iit.eventbooking.eventservice.repository;

import tn.iit.eventbooking.eventservice.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
