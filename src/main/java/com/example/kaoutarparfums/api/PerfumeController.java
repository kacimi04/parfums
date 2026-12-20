package com.example.kaoutarparfums.api;

import com.example.kaoutarparfums.service.PerfumeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/parfums")
public class PerfumeController {

    private final PerfumeService perfumeService;

    public PerfumeController(PerfumeService perfumeService) {
        this.perfumeService = perfumeService;
    }

    @GetMapping
    public List<PerfumeResponse> getAll(@RequestParam(required = false) String countryCode) {
        return perfumeService.getAll(countryCode);
    }

    @GetMapping("/{id}")
    public PerfumeResponse getById(@PathVariable UUID id, @RequestParam(required = false) String countryCode) {
        return perfumeService.getById(id, countryCode);
    }
}

