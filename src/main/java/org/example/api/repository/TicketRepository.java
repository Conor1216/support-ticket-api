package org.example.api.repository;

import org.example.api.model.Ticket;

import java.util.List;
import java.util.Optional;

/** Stores and retrieves tickets. Implementations own storage and ID allocation. */
public interface TicketRepository {
    /**
     * Returns a snapshot of all records in ascending ID order.
     * Returns an empty list when storage is empty.
     */
    List<Ticket> findAll();

    /**
     * Finds the record with the given ID.
     * @return the record, or an empty Optional when the ID is unknown
     */
    Optional<Ticket> findById(long id);

    /**
     * Stores a new record and assigns a unique positive ID.
     * @param subject the text to store
     * @param status the initial status supplied by the service
     * @return the stored record, including its assigned ID
     */
    Ticket insert(String subject, Ticket.Status status);

    /**
     * Replaces the record with the same ID.
     * @throws java.util.NoSuchElementException if the ID is unknown
     */
    void update(Ticket record);

    /**
     * Removes the record with the given ID.
     * @throws java.util.NoSuchElementException if the ID is unknown
     */
    void deleteById(long id);
}
