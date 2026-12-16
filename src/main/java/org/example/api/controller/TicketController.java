package org.example.api.controller;

import org.example.api.model.Ticket;
import org.example.api.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping("")
    public List<Ticket> getAllTickets() {
        return service.listAll();
    }

    @GetMapping("/list")
    public List<Ticket> listTickets() {
        return service.listAll();
    }   

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable("id") long id) {
        return service.getById(id);
    }

    @GetMapping("/status/{status}")
    public List<Ticket> getTicketsByStatus(@PathVariable("status") String status) {
        Ticket.Status ticketStatus;
        try {
            ticketStatus = Ticket.Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        return service.listByStatus(ticketStatus);
    }

    @PostMapping("")
    public Ticket createTicket(@RequestParam("subject") String subject) {
        return service.create(subject);
    }

    @PostMapping("/{id}/edit")
    public Ticket editTicket(@PathVariable("id") long id, @RequestParam("subject") String subject) {
        return service.edit(id, subject);
    }

    @PostMapping("/{id}/start")
    public Ticket startTicket(@PathVariable("id") long id) {
        return service.start(id);
    }

    @PostMapping("/{id}/resolve")
    public Ticket resolveTicket(@PathVariable("id") long id) {
        return service.resolve(id);
    }

    @PostMapping("/{id}/delete")
    public void deleteTicket(@PathVariable("id") long id) {
        service.delete(id);
    }


    // TODO: Choose and add the class-level mapping and the eight endpoint methods using GET and POST.
    // TODO: Define how requests carry input and translate service outcomes to HTTP responses.
}
