package com.group121.ticketing_system.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.group121.ticketing_system.model.TicketType;
import com.group121.ticketing_system.service.TicketService;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public TicketType createTicketType(@RequestBody TicketType ticket) {
        return ticketService.createTicketType(ticket);
    }

    @GetMapping
    public List<TicketType> getAllTicketTypes() {
        return ticketService.getAllTicketTypes();
    }

    @GetMapping("/{id}")
    public TicketType getTicketTypeById(@PathVariable String id) {
        return ticketService.getTicketTypeById(id);
    }

    @PutMapping("/{id}")
    public TicketType updateTicketType(@PathVariable String id, @RequestBody TicketType ticket) {
        return ticketService.updateTicketType(id, ticket);
    }

    @DeleteMapping("/{id}")
    public String deleteTicketType(@PathVariable String id) {
        return ticketService.deleteTicketType(id);
    }
}
