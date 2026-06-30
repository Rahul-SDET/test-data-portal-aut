package com.rahul.sdet.aut.exception;

public class RecordNotFoundException extends RuntimeException {
    public RecordNotFoundException(Long id) {
        super("TestRecord not found with id: " + id);
    }
}
