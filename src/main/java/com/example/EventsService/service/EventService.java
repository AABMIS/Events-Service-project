/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.EventsService.service;
import com.example.EventsService.model.Event;
import java.util.List;
import java.util.Optional;

public interface EventService {
    Event create(Event event);
    Optional<Event> getById(Long id);
    List<Event> getAll();
    List<Event> getByClubId(Long clubId);
    Event update(Long id, Event event);
    void delete(Long id);
}