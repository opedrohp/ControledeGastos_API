package com.financeapi.dto;

import com.financeapi.model.Category;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
@AllArgsConstructor
public class MonthlySummaryDTO {

    private int year;
    private int month;
    private BigDecimal totalAmount;
    private long totalExpenses;
    private Map<Category, BigDecimal> totalByCategory;
}
