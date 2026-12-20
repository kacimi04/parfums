package com.example.kaoutarparfums.repository;

import com.example.kaoutarparfums.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StoreRepository extends JpaRepository<Store, UUID> {
}

