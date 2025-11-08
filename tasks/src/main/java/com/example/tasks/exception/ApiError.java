package com.example.tasks.exception;

import java.time.OffsetDateTime;

public class ApiError
{
    private OffsetDateTime timestamp = OffsetDateTime.now();
    private int status;
    private String message;
    private String path;

    public ApiError(int status, String message, String path)
    {
        this.status = status;
        this.message = message;
        this.path = path;
    }

    public OffsetDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public String getPath() { return path; }
}
