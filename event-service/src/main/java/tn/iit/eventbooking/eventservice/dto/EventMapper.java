
package tn.iit.eventbooking.eventservice.dto;

import tn.iit.eventbooking.eventservice.entity.Event;

public class EventMapper {

    private EventMapper() {
    }

    public static Event toEntity(EventRequest request) {
        Event event = new Event();

        event.setName(request.getName());
        event.setDescription(request.getDescription());
        event.setDate(request.getDate());
        event.setLocation(request.getLocation());
        event.setCapacity(request.getCapacity());
        event.setAvailableSeats(request.getCapacity());

        return event;
    }

    public static EventResponse toResponse(Event event) {
        return new EventResponse(
                event.getId(),
                event.getName(),
                event.getDescription(),
                event.getDate(),
                event.getLocation(),
                event.getCapacity(),
                event.getAvailableSeats()
        );
    }
}
