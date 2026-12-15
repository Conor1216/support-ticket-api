package controller;

import org.example.api.controller.TicketController;
import org.example.api.model.Ticket;
import org.example.api.service.TicketService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class TicketControllerTest {

    private final TicketService service = mock(TicketService.class);
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new TicketController(service)).build();

    @Test
    void listsAllTicketsAsJson() throws Exception {
        // set up the mock
        when(service.listAll()).thenReturn(
                List.of(new Ticket(1, "Test", Ticket.Status.IN_PROGRESS)));

        mvc.perform(get("/tickets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].subject").value("Test"));
    }

    @Test
    void listsTicketsFromTheListEndpointAsJson() throws Exception {
        when(service.listAll()).thenReturn(
                List.of(new Ticket(1, "Test", Ticket.Status.IN_PROGRESS)));

        mvc.perform(get("/tickets/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].subject").value("Test"));
    }

    @Test
    void returnsTheTicketByIdAsJson() throws Exception {
        when(service.getById(1L)).thenReturn(
                new Ticket(1, "Test", Ticket.Status.IN_PROGRESS));

        mvc.perform(get("/tickets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.subject").value("Test"));
    }

    @Test
    void listsTicketsByStatusAsJson() throws Exception {
        when(service.listByStatus(Ticket.Status.IN_PROGRESS)).thenReturn(
                List.of(new Ticket(1, "Test", Ticket.Status.IN_PROGRESS)));

        mvc.perform(get("/tickets/status/in_progress"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].subject").value("Test"));
    }

    @Test
    void returnsTheCreatedTicketAsJson() throws Exception {
        when(service.create("Test")).thenReturn(
                new Ticket(10, "Test", Ticket.Status.IN_PROGRESS));

        mvc.perform(post("/tickets").param("subject", "Test"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.subject").value("Test"));
    }

    @Test
    void returnsTheEditedTicketAsJson() throws Exception {
        when(service.edit(1L, "New subject")).thenReturn(
                new Ticket(1, "New subject", Ticket.Status.IN_PROGRESS));

        mvc.perform(post("/tickets/{id}/edit", 1L).param("subject", "New subject"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subject").value("New subject"));
    }

    @Test
    void returnsTheStartedTicketAsJson() throws Exception {
        when(service.start(1L)).thenReturn(
                new Ticket(1, "Test", Ticket.Status.IN_PROGRESS));

        mvc.perform(post("/tickets/{id}/start", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void returnsTheResolvedTicketAsJson() throws Exception {
        when(service.resolve(1L)).thenReturn(
                new Ticket(1, "Test", Ticket.Status.RESOLVED));

        mvc.perform(post("/tickets/{id}/resolve", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("RESOLVED"));
    }

    @Test
    void deletesTheTicketThroughTheService() throws Exception {
        mvc.perform(post("/tickets/{id}/delete", 5L))
                .andExpect(status().isOk());

        verify(service).delete(5L);
    }
}