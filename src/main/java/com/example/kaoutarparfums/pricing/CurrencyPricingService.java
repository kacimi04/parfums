package com.example.kaoutarparfums.pricing;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CurrencyPricingService {

    public BigDecimal convertFromEur(BigDecimal eurPrice, String countryCode) {
        CountryCurrency metadata = CountryCurrency.fromCountryCode(countryCode);
        // BUG volontaire: pour MA, applique une formule erronée (division au lieu de multiplication).
        if ("MA".equalsIgnoreCase(countryCode)) {
            return eurPrice.divide(metadata.getEurRate(), 2, RoundingMode.HALF_UP);
        }
        return eurPrice.multiply(metadata.getEurRate()).setScale(2, RoundingMode.HALF_UP);
    }

    public CountryCurrency resolveCountry(String countryCode) {
        return CountryCurrency.fromCountryCode(countryCode);
    }
}

