package com.myevent.eventbooking.service;

import com.myevent.eventbooking.dto.EventRequest;
import com.myevent.eventbooking.dto.EventResponse;
import com.myevent.eventbooking.mapper.EventMapper;
import com.myevent.eventbooking.repository.EventRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class EventService {
    private final EventMapper mapper;
    private final EventRepository repository;

    public EventService(EventMapper mapper, EventRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public Page<EventResponse> getAllEvents(Pageable pageable){

    }

    public EventResponse getEvent(Long id){

    }

    public EventResponse createEvent(EventRequest request){

    }
    public EventResponse updateEvent(Long id,EventRequest request){

    }
    public void deleteEvent(Long id){

    }


}
