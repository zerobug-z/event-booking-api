package com.myevent.eventbooking.service;

import com.myevent.eventbooking.dto.EventRequest;
import com.myevent.eventbooking.dto.EventResponse;
import com.myevent.eventbooking.exception.EventNotFoundException;
import com.myevent.eventbooking.mapper.EventMapper;
import com.myevent.eventbooking.model.Event;
import com.myevent.eventbooking.repository.EventRepository;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.function.Function;

@Service
public class EventService {
    private final EventMapper mapper;
    private final EventRepository repository;


    public EventService(EventMapper mapper, EventRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public Page<EventResponse> getAllEvents(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResponse);
    }

    public EventResponse getEvent(Long id) {
        return mapper.toResponse(repository.findById(id).orElseThrow(() -> new EventNotFoundException(id)));
    }

    public EventResponse createEvent(EventRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));

    }

    @Transactional
    public EventResponse updateEvent(Long id, EventRequest request) {
        Event updatedEvent = mapper.applyUpdate(request, repository.findById(id).orElseThrow(() -> new EventNotFoundException(id)));
        return mapper.toResponse(updatedEvent);
    }

    public void deleteEvent(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new EventNotFoundException(id);
        }
    }


}
