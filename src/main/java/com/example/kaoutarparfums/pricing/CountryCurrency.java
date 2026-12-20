package com.example.kaoutarparfums.pricing;

import java.math.BigDecimal;
import java.util.Arrays;

public enum CountryCurrency {
    FR("FR", "France", "EUR", new BigDecimal("1.00")),
    MA("MA", "Maroc", "MAD", new BigDecimal("10.80")),
    US("US", "United States", "USD", new BigDecimal("1.10")),
    AE("AE", "United Arab Emirates", "AED", new BigDecimal("4.04"));

    private final String countryCode;
    private final String countryName;
    private final String currency;
    private final BigDecimal eurRate;

    CountryCurrency(String countryCode, String countryName, String currency, BigDecimal eurRate) {
        this.countryCode = countryCode;
        this.countryName = countryName;
        this.currency = currency;
        this.eurRate = eurRate;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public String getCurrency() {
        return currency;
    }

    public BigDecimal getEurRate() {
        return eurRate;
    }

    public static CountryCurrency fromCountryCode(String code) {
        return Arrays.stream(values())
                .filter(item -> item.countryCode.equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Country code not supported: " + code));
    }
}

