package com.example.tasks.exception;

public class ResourceNotFoundException extends RuntimeException
{
    public ResourceNotFoundException(String msg) { super(msg); }
}
