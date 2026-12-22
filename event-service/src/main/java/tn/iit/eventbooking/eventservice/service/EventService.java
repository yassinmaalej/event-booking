
package tn.iit.eventbooking.eventservice.service;

import tn.iit.eventbooking.eventservice.entity.Event;
import tn.iit.eventbooking.eventservice.exception.EventNotFoundException;
import tn.iit.eventbooking.eventservice.exception.InsufficientSeatsException;
import tn.iit.eventbooking.eventservice.exception.InvalidSeatCountException;
import tn.iit.eventbooking.eventservice.repository.EventRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Create an event
    public Event createEvent(Event event) {
        event.setAvailableSeats(event.getCapacity());
        return eventRepository.save(event);
    }

    // Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Get an event by ID
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    // Update an event
    public Event updateEvent(Long id, Event updatedEvent) {
        Event existingEvent = getEventById(id);

        int reservedSeats = existingEvent.getCapacity()
                - existingEvent.getAvailableSeats();

        if (updatedEvent.getCapacity() < reservedSeats) {
            throw new IllegalArgumentException(
                    "Capacity cannot be less than already reserved seats"
            );
        }

        existingEvent.setName(updatedEvent.getName());
        existingEvent.setDescription(updatedEvent.getDescription());
        existingEvent.setDate(updatedEvent.getDate());
        existingEvent.setLocation(updatedEvent.getLocation());
        existingEvent.setCapacity(updatedEvent.getCapacity());

        existingEvent.setAvailableSeats(
                updatedEvent.getCapacity() - reservedSeats
        );

        return eventRepository.save(existingEvent);
    }

    // Delete an event
    public void deleteEvent(Long id) {
        Event event = getEventById(id);
        eventRepository.delete(event);
    }

    // Reserve seats
    public Event reserveSeats(Long id, Integer numberOfSeats) {
        Event event = getEventById(id);

        if (numberOfSeats == null || numberOfSeats <= 0) {
            throw new InvalidSeatCountException();
        }

        if (event.getAvailableSeats() < numberOfSeats) {
            throw new InsufficientSeatsException();
        }

        event.setAvailableSeats(
                event.getAvailableSeats() - numberOfSeats
        );

        return eventRepository.save(event);
    }
}
