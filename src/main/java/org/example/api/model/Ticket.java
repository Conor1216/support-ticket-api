package org.example.api.model;

public record Ticket(long id, String subject, Status status) {
    public enum Status {
        OPEN, IN_PROGRESS, RESOLVED
    }
}
