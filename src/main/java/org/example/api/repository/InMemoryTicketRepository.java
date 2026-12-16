package org.example.api.repository;

import org.example.api.model.Ticket;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryTicketRepository implements TicketRepository {
    // TODO: Choose in-memory storage and seed two records. See the README.

    private final List<Ticket> tickets = new ArrayList<>(List.of(
            new Ticket(1, "First ticket", Ticket.Status.OPEN),
            new Ticket(2, "Second ticket", Ticket.Status.RESOLVED)
    ));

    @Override
    public List<Ticket> findAll() {
        return tickets;
    }

    @Override
    public Optional<Ticket> findById(long id) {
        return tickets.stream().filter(ticket -> ticket.id() == id).findFirst();
    }

    @Override
    public Ticket insert(String subject, Ticket.Status status) {
        long newId = tickets.stream().mapToLong(Ticket::id).max().orElse(0) + 1;
        Ticket newTicket = new Ticket(newId, subject, status);
        tickets.add(newTicket);
        return newTicket;
    }

    @Override
    public void update(Ticket record) {
        tickets.replaceAll(ticket -> ticket.id() == record.id() ? record : ticket);
    }

    @Override
    public void deleteById(long id) {
        tickets.removeIf(ticket -> ticket.id() == id);
    }
}
