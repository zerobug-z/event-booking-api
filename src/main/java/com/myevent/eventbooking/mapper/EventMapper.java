package com.myevent.eventbooking.mapper;

import com.myevent.eventbooking.dto.EventRequest;
import com.myevent.eventbooking.dto.EventResponse;
import com.myevent.eventbooking.model.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public Event toEntity(EventRequest request) {
        Event event = new Event();
        event.setName(request.name());
        event.setDescription(request.description());
        event.setVenue(request.venue());
        event.setStartTime(request.startTime());
        event.setCapacity(request.capacity());
        event.setPrice(request.price());

        return event;
    }

    public EventResponse toResponse(Event event) {
        return new EventResponse(event.getId(), event.getName(), event.getDescription(), event.getVenue(), event.getStartTime(), event.getCapacity(), event.getPrice(), event.getCapacity());
    }

    public Event applyUpdate(EventRequest request, Event event){
        event.setName(request.name());
        event.setDescription(request.description());
        event.setVenue(request.venue());
        event.setCapacity(request.capacity());
        event.setStartTime(request.startTime());
        event.setPrice(request.price());

        return event;
    }
}
