/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.EventsService.service;

import com.example.EventsService.model.Event;
import com.example.EventsService.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository repo;

    public EventServiceImpl(EventRepository repo) {
        this.repo = repo;
    }

    @Override
    public Event create(Event event) {
        return repo.save(event);
    }

    @Override
    public Optional<Event> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Event> getAll() {
        return repo.findAll();
    }

    @Override
    public List<Event> getByClubId(Long clubId) {
        return repo.findByClubId(clubId);
    }

    @Override
    public Event update(Long id, Event event) {
        return repo.findById(id).map(existing -> {
            existing.setClubId(event.getClubId());
            existing.setTitle(event.getTitle());
            existing.setCategory(event.getCategory());
            existing.setStatus(event.getStatus());
            existing.setIsPaid(event.getIsPaid());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Event not found"));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}