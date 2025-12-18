package com.taxmanagement.service.impl;

import com.taxmanagement.dto.TaxDTO;
import com.taxmanagement.entity.Tax;
import com.taxmanagement.exception.ResourceNotFoundException;
import com.taxmanagement.repository.TaxRepository;
import com.taxmanagement.service.TaxService;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaxServiceImpl implements TaxService {

    private final TaxRepository taxRepository;
    private final ModelMapper modelMapper;

    public TaxServiceImpl(TaxRepository taxRepository, ModelMapper modelMapper) {
        this.taxRepository = taxRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public TaxDTO createTax(TaxDTO taxDTO) {
        Tax tax = modelMapper.map(taxDTO, Tax.class);
        Tax savedTax = taxRepository.save(tax);
        return modelMapper.map(savedTax, TaxDTO.class);
    }

    @Override
    public List<TaxDTO> getAllTaxes() {
        return taxRepository.findAll()
                .stream()
                .map(tax -> modelMapper.map(tax, TaxDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public TaxDTO getTaxById(Long id) {
        Tax tax = taxRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tax not found"));
        return modelMapper.map(tax, TaxDTO.class);
    }

    @Override
    public TaxDTO updateTax(Long id, TaxDTO taxDTO) {
        Tax existingTax = taxRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tax not found"));

        // Ensure DTO ID matches path ID
        taxDTO.setTaxFormId(id);

        modelMapper.map(taxDTO, existingTax); // update fields

        Tax updatedTax = taxRepository.save(existingTax);
        return modelMapper.map(updatedTax, TaxDTO.class);
    }

    @Override
    public void deleteTaxById(Long id) {
        if (!taxRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tax not found");
        }
        taxRepository.deleteById(id);
    }
}
