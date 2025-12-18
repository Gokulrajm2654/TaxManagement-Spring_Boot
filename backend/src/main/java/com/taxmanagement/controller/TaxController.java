package com.taxmanagement.controller;

import com.taxmanagement.dto.TaxDTO;
import com.taxmanagement.service.TaxService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taxes")
public class TaxController {

    private final TaxService taxService;

    public TaxController(TaxService taxService) {
        this.taxService = taxService;
    }

    @PostMapping
    public ResponseEntity<TaxDTO> createTax(@Valid @RequestBody TaxDTO taxDTO) {
        TaxDTO created = taxService.createTax(taxDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaxDTO>> getAllTaxes() {
        return ResponseEntity.ok(taxService.getAllTaxes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaxDTO> getTaxById(@PathVariable Long id) {
        TaxDTO tax = taxService.getTaxById(id);
        return ResponseEntity.ok(tax);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaxDTO> updateTax(@PathVariable Long id,
                                            @Valid @RequestBody TaxDTO taxDTO) {
        TaxDTO updated = taxService.updateTax(id, taxDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaxById(@PathVariable Long id) {
        taxService.deleteTaxById(id);
        return ResponseEntity.noContent().build();
    }
}
