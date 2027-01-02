package com.example.orders.web;

public class InvalidSortException extends RuntimeException {
    public InvalidSortException(String property) {
        super("Cannot sort by: " + property);
    }
    
}
