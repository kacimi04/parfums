package com.example.kaoutarparfums.repository;

import com.example.kaoutarparfums.model.Perfume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PerfumeRepository extends JpaRepository<Perfume, UUID> {

    List<Perfume> findDistinctByStoresCountryCodeIgnoreCase(String countryCode);

    Optional<Perfume> findByIdAndStoresCountryCodeIgnoreCase(UUID id, String countryCode);
}

