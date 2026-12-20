package com.example.kaoutarparfums.api;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record PerfumeResponse(
        UUID id,
        String reference,
        String brand,
        BigDecimal basePrice,
        String baseCurrency,
        List<StoreAvailabilityResponse> stores
) {
}

