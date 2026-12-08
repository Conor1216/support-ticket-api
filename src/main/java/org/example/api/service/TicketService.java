package org.example.api.service;

import org.example.api.model.Ticket;

import java.util.List;

/** Provides the operations and workflow rules used by the API. */
public interface TicketService {
    /** Returns all records in ascending ID order. */
    List<Ticket> listAll();

    /**
     * Returns the record with the given ID.
     * @throws java.util.NoSuchElementException if the ID is unknown
     */
    Ticket getById(long id);

    /**
     * Creates a record with status {@code OPEN}.
     * @param subject the text supplied by the caller
     * @return the saved record, including its assigned ID
     * @throws IllegalArgumentException if the text is null or blank
     */
    Ticket create(String subject);

    /**
     * Changes an existing record from {@code IN_PROGRESS} to {@code RESOLVED}.
     * Preserves its ID and text. A rejected request leaves storage unchanged.
     * @return the updated record
     * @throws java.util.NoSuchElementException if the ID is unknown
     * @throws IllegalStateException if the record is in any other status
     */
    Ticket resolve(long id);

    /**
     * Returns records with the requested status in ascending ID order.
     * Returns an empty list when there are no matches.
     * @throws IllegalArgumentException if the status is null
     */
    List<Ticket> listByStatus(Ticket.Status status);

    /**
     * Changes the text while preserving the ID and status.
     * @throws IllegalArgumentException if the text is null or blank
     * @throws java.util.NoSuchElementException if the ID is unknown
     * @throws IllegalStateException if the existing record is RESOLVED
     */
    Ticket edit(long id, String subject);

    /**
     * Advances a record from OPEN to IN_PROGRESS, preserving the ID and text.
     * @throws java.util.NoSuchElementException if the ID is unknown
     * @throws IllegalStateException if the record is in any other status
     */
    Ticket start(long id);

    /**
     * Deletes a record in RESOLVED status.
     * @throws java.util.NoSuchElementException if the ID is unknown
     * @throws IllegalStateException if the record is in any other status
     */
    void delete(long id);
}
