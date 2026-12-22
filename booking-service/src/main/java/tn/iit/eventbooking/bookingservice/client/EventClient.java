
package tn.iit.eventbooking.bookingservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "event-service",
        url = "${services.event.url}"
)
public interface EventClient {

    @GetMapping("/api/events/{id}")
    Object getEventById(@PathVariable("id") Long id);

    @PatchMapping("/api/events/{id}/reserve")
    Object reserveSeats(
            @PathVariable("id") Long id,
            @RequestParam("numberOfSeats") Integer numberOfSeats
    );
}
