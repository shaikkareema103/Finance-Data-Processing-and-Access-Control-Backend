package com.finance.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FinancialRecordRequest {

    @NotNull
    private BigDecimal amount;

    @NotNull
    private String type;

    private String category;

    private LocalDate date;

    private String notes;
}