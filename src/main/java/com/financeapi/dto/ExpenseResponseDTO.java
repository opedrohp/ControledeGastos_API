package com.financeapi.dto;

import com.financeapi.model.Category;
import com.financeapi.model.Expense;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseResponseDTO {

    private Long id;
    private String description;
    private BigDecimal amount;
    private Category category;
    private LocalDate date;
    private String notes;

    public static ExpenseResponseDTO fromEntity(Expense expense) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.setId(expense.getId());
        dto.setDescription(expense.getDescription());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setDate(expense.getDate());
        dto.setNotes(expense.getNotes());
        return dto;
    }
}
