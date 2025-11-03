package com.devtiro.tickets.services;

import com.devtiro.tickets.domain.CreateEventRequest;
import com.devtiro.tickets.domain.UpdateEventRequest;
import com.devtiro.tickets.domain.entities.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public interface EventService {
    Event createEvent(UUID organizer_id, CreateEventRequest event);
    Page<Event> listEventsForOrganizer(UUID organizer_id, Pageable pageable);
    Optional<Event> getEventForOrganizer(UUID organizerId, UUID id);
    Event updateEvent(UUID organizerId, UUID id, UpdateEventRequest event);
    void deleteEventForOrganizer(UUID organizerId, UUID id);
    Page<Event> ListPublishedEvents(Pageable pageable);
    Page<Event> searchPublishedEvents(String query ,Pageable pageable);
    Optional<Event> getPublishedEvent(UUID id);
}
