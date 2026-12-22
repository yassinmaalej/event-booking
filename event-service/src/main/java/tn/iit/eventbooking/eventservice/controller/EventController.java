
package tn.iit.eventbooking.eventservice.controller;

import jakarta.validation.Valid;
import tn.iit.eventbooking.eventservice.dto.EventMapper;
import tn.iit.eventbooking.eventservice.dto.EventRequest;
import tn.iit.eventbooking.eventservice.dto.EventResponse;
import tn.iit.eventbooking.eventservice.entity.Event;
import tn.iit.eventbooking.eventservice.service.EventService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // Create an event
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse createEvent(
            @Valid @RequestBody EventRequest request) {

        Event event = EventMapper.toEntity(request);

        return EventMapper.toResponse(
                eventService.createEvent(event)
        );
    }

    // Get all events
    @GetMapping
    public List<EventResponse> getAllEvents() {
        return eventService.getAllEvents()
                .stream()
                .map(EventMapper::toResponse)
                .toList();
    }

    // Get event by ID
    @GetMapping("/{id}")
    public EventResponse getEventById(@PathVariable Long id) {
        return EventMapper.toResponse(
                eventService.getEventById(id)
        );
    }

    // Update an event
    @PutMapping("/{id}")
    public EventResponse updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventRequest request) {

        Event updatedEvent = EventMapper.toEntity(request);

        return EventMapper.toResponse(
                eventService.updateEvent(id, updatedEvent)
        );
    }

    // Delete an event
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }

    // Reserve seats
    @PatchMapping("/{id}/reserve")
    public EventResponse reserveSeats(
            @PathVariable Long id,
            @RequestParam Integer numberOfSeats) {

        return EventMapper.toResponse(
                eventService.reserveSeats(id, numberOfSeats)
        );
    }
}
