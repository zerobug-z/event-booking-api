package com.myevent.eventbooking.exception;

public class EventNotFoundException extends RuntimeException{

    public EventNotFoundException(Long id){
        super(String.format("Event not found with id : %d",id));
    }
}
