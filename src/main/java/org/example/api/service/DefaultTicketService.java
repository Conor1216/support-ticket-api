package org.example.api.service;

import org.example.api.model.Ticket;
import org.example.api.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultTicketService implements TicketService {
    private final TicketRepository repository;

    public DefaultTicketService(TicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Ticket> listAll() {
        return repository.findAll();
    }

    @Override
    public Ticket getById(long id) {
        return repository.findById(id).get();
    }

    @Override
    public Ticket create(String subject) {
        return repository.insert(subject, Ticket.Status.OPEN);
    }

    @Override
    public Ticket resolve(long id) {
        return repository.findById(id)
                .map(ticket -> {
                    Ticket resolvedTicket = new Ticket(ticket.id(), ticket.subject(), Ticket.Status.RESOLVED);
                    repository.update(resolvedTicket);
                    return resolvedTicket;
                })
                .orElseThrow(() -> new IllegalArgumentException("Ticket " + id + " not found"));
    }

    @Override
    public List<Ticket> listByStatus(Ticket.Status status) {
        return repository.findAll().stream()
                .filter(ticket -> ticket.status() == status)
                .toList();
    }

    @Override
    public Ticket edit(long id, String subject) {
        return repository.findById(id)
                .map(ticket -> {
                    Ticket updatedTicket = new Ticket(ticket.id(), subject, ticket.status());
                    repository.update(updatedTicket);
                    return updatedTicket;
                })
                .orElseThrow(() -> new IllegalArgumentException("Ticket " + id + " not found"));
    }

    @Override
    public Ticket start(long id) {
        return repository.findById(id)
                .map(ticket -> {
                    Ticket startedTicket = new Ticket(ticket.id(), ticket.subject(), Ticket.Status.IN_PROGRESS);
                    repository.update(startedTicket);
                    return startedTicket;
                })
                .orElseThrow(() -> new IllegalArgumentException("Ticket " + id + " not found"));
    }

    @Override
    public void delete(long id) {
        repository.deleteById(id);
    }
}
