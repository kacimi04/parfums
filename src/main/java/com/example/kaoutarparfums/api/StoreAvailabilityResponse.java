package com.example.kaoutarparfums.api;

import java.math.BigDecimal;
import java.util.UUID;

public record StoreAvailabilityResponse(
        UUID storeId,
        String storeName,
        String countryCode,
        String country,
        String currency,
        BigDecimal localPrice
) {
}

