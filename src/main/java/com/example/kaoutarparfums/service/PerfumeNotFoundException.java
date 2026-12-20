package com.example.kaoutarparfums.service;

import java.util.UUID;

public class PerfumeNotFoundException extends RuntimeException {

    public PerfumeNotFoundException(UUID id) {
        super("Perfume not found for id: " + id);
    }
}

