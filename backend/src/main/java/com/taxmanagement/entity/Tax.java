package com.taxmanagement.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "taxes")
public class Tax {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tax_form_id")
    private Long taxFormId;

    @Column(name = "form_type", nullable = false)
    private String formType;

    @Column(name = "filling_date", nullable = false)
    private LocalDate fillingDate;

    @Column(name = "total_tax_amount", nullable = false)
    private BigDecimal totalTaxAmount;

    @Column(name = "user_id", nullable = false)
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
