package com.taxmanagement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxDTO {

    private Long taxFormId;

    @NotBlank(message = "Form type must not be blank")
    private String formType;

    @NotNull(message = "Filling date is required")
    @PastOrPresent(message = "Filling date must be current or past")
    private LocalDate fillingDate;

    @NotNull(message = "Total tax amount is required")
    @Positive(message = "Total tax amount must be positive")
    private BigDecimal totalTaxAmount;

    @NotNull(message = "User ID is required")
    private Long userId;

    public Long getTaxFormId() {
        return taxFormId;
    }

    public void setTaxFormId(Long taxFormId) {
        this.taxFormId = taxFormId;
    }

    public String getFormType() {
        return formType;
    }

    public void setFormType(String formType) {
        this.formType = formType;
    }

    public LocalDate getFillingDate() {
        return fillingDate;
    }

    public void setFillingDate(LocalDate fillingDate) {
        this.fillingDate = fillingDate;
    }

    public BigDecimal getTotalTaxAmount() {
        return totalTaxAmount;
    }

    public void setTotalTaxAmount(BigDecimal totalTaxAmount) {
        this.totalTaxAmount = totalTaxAmount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
