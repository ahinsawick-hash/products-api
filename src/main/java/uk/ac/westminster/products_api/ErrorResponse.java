package uk.ac.westminster.products_api;

import java.time.LocalDateTime;

// The JSON body returned for every error
public class ErrorResponse {

    private final String message;
    private final int status;
    private final LocalDateTime timestamp;

    public ErrorResponse(String message, int status) {
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    // getters - Jackson needs them to serialise this into JSON
    public String getMessage() { return message; }
    public int getStatus() { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
