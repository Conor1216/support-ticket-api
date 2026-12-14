package service;

import org.example.api.model.Ticket;
import org.example.api.repository.InMemoryTicketRepository;
import org.example.api.repository.TicketRepository;
import org.example.api.service.DefaultTicketService;
import org.example.api.service.TicketService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ServiceTest {
    private final TicketRepository repository = mock(TicketRepository.class);
    private final DefaultTicketService service = new DefaultTicketService(repository);

    @Test
    void listsTicketsFromTheRepository() {
        var tickets = List.of(new Ticket(1, "Issue with login", Ticket.Status.OPEN));
        when(repository.findAll()).thenReturn(tickets);

        assertEquals(tickets, service.listAll());
    }

    @Test
    void getsTicketByIdFromTheRepository() {
        var ticket = new Ticket(1, "Issue with login", Ticket.Status.OPEN);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ticket));

        assertEquals(ticket, service.getById(1L));
    }

    @Test
    void createsTicketAndSavesIt() {
        var newTicket = new Ticket(1, "New issue", Ticket.Status.OPEN);
        when(repository.insert("New issue", Ticket.Status.OPEN)).thenReturn(newTicket);

        assertEquals(newTicket, service.create("New issue"));
        verify(repository).insert("New issue", Ticket.Status.OPEN);
    }

    @Test
    void resolvesTicketAndSavesIt() {
        var ticket = new Ticket(1, "Issue with login", Ticket.Status.OPEN);
        var resolvedTicket = new Ticket(1, "Issue with login", Ticket.Status.RESOLVED);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ticket));

        assertEquals(resolvedTicket, service.resolve(1L));
        verify(repository).update(resolvedTicket);
    }

    @Test
    void listsTicketsByStatus() {
        var tickets = List.of(
                new Ticket(1, "Issue with login", Ticket.Status.OPEN),
                new Ticket(2, "Issue with logout", Ticket.Status.RESOLVED)
        );
        when(repository.findAll()).thenReturn(tickets);

        assertEquals(List.of(tickets.get(0)), service.listByStatus(Ticket.Status.OPEN));
    }

    @Test
    void editsTicketAndSavesIt() {
        var ticket = new Ticket(1, "Issue with login", Ticket.Status.OPEN);
        var updatedTicket = new Ticket(1, "Updated issue", Ticket.Status.OPEN);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ticket));

        assertEquals(updatedTicket, service.edit(1L, "Updated issue"));
        verify(repository).update(updatedTicket);
    }

    @Test
    void startsTicketAndSavesIt() {
        var ticket = new Ticket(1, "Issue with login", Ticket.Status.OPEN);
        var startedTicket = new Ticket(1, "Issue with login", Ticket.Status.IN_PROGRESS);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ticket));

        assertEquals(startedTicket, service.start(1L));
        verify(repository).update(startedTicket);
    }

    @Test
    void deletesTicket() {
        service.delete(1L);
        verify(repository).deleteById(1L);
    }
}
