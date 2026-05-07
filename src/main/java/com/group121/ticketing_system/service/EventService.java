package com.group121.ticketing_system.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.group121.ticketing_system.model.Event;

@Service
public class EventService {

    private final List<Event> events = new ArrayList<>();

    public Event createEvent(Event event) {
        events.add(event);
        return event;
    }

    public List<Event> getAllEvents() {
        return events;
    }

    public Event updateEvent(String id, Event updatedEvent) {
        for (Event event : events) {
            if (event.getId().equals(id)) {
                event.setName(updatedEvent.getName());
                event.setLocation(updatedEvent.getLocation());
                return event;
            }
        }
        return null;
    }

    public boolean deleteEvent(String id) {
        return events.removeIf(event -> event.getId().equals(id));
    }

}