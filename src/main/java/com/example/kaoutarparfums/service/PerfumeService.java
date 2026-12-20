package com.example.kaoutarparfums.service;

import com.example.kaoutarparfums.api.PerfumeResponse;
import com.example.kaoutarparfums.api.StoreAvailabilityResponse;
import com.example.kaoutarparfums.model.Perfume;
import com.example.kaoutarparfums.model.Store;
import com.example.kaoutarparfums.pricing.CountryCurrency;
import com.example.kaoutarparfums.pricing.CurrencyPricingService;
import com.example.kaoutarparfums.repository.PerfumeRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class PerfumeService {

    private final PerfumeRepository perfumeRepository;
    private final CurrencyPricingService currencyPricingService;

    public PerfumeService(PerfumeRepository perfumeRepository, CurrencyPricingService currencyPricingService) {
        this.perfumeRepository = perfumeRepository;
        this.currencyPricingService = currencyPricingService;
    }

    public List<PerfumeResponse> getAll(String countryCode) {
        String normalizedCountryCode = validateCountryIfPresent(countryCode);

        List<Perfume> perfumes = normalizedCountryCode == null
                ? perfumeRepository.findAll()
                : perfumeRepository.findDistinctByStoresCountryCodeIgnoreCase(normalizedCountryCode);

        return perfumes.stream()
                .map(perfume -> toResponse(perfume, normalizedCountryCode))
                .toList();
    }

    public PerfumeResponse getById(UUID id, String countryCode) {
        String normalizedCountryCode = validateCountryIfPresent(countryCode);

        Perfume perfume = (normalizedCountryCode == null)
                ? perfumeRepository.findById(id).orElseThrow(() -> new PerfumeNotFoundException(id))
                : perfumeRepository.findByIdAndStoresCountryCodeIgnoreCase(id, normalizedCountryCode)
                .orElseThrow(() -> new PerfumeNotFoundException(id));

        return toResponse(perfume, normalizedCountryCode);
    }

    private PerfumeResponse toResponse(Perfume perfume, String countryCode) {
        List<StoreAvailabilityResponse> stores = perfume.getStores().stream()
                .filter(store -> countryCode == null || store.getCountryCode().equalsIgnoreCase(countryCode))
                .sorted(Comparator.comparing(Store::getName))
                .map(store -> {
                    CountryCurrency country = currencyPricingService.resolveCountry(store.getCountryCode());
                    return new StoreAvailabilityResponse(
                            store.getId(),
                            store.getName(),
                            country.getCountryCode(),
                            country.getCountryName(),
                            country.getCurrency(),
                            currencyPricingService.convertFromEur(perfume.getPrice(), store.getCountryCode())
                    );
                })
                .toList();

        return new PerfumeResponse(
                perfume.getId(),
                perfume.getReference(),
                perfume.getBrand(),
                perfume.getPrice(),
                "EUR",
                stores
        );
    }

    private String validateCountryIfPresent(String countryCode) {
        if (countryCode == null || countryCode.isBlank()) {
            return null;
        }
        String normalized = normalize(countryCode);
        currencyPricingService.resolveCountry(normalized);
        return normalized;
    }

    private String normalize(String countryCode) {
        return countryCode.toUpperCase(Locale.ROOT);
    }
}
