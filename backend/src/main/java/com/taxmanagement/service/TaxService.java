package com.taxmanagement.service;

import com.taxmanagement.dto.TaxDTO;
import java.util.List;

public interface TaxService {

    TaxDTO createTax(TaxDTO taxDTO);

    List<TaxDTO> getAllTaxes();

    TaxDTO getTaxById(Long id);

    TaxDTO updateTax(Long id, TaxDTO taxDTO);

    void deleteTaxById(Long id);
}
