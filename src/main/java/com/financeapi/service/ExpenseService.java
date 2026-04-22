package com.financeapi.service;

import com.financeapi.dto.ExpenseRequestDTO;
import com.financeapi.dto.ExpenseResponseDTO;
import com.financeapi.dto.MonthlySummaryDTO;
import com.financeapi.exception.ExpenseNotFoundException;
import com.financeapi.model.Category;
import com.financeapi.model.Expense;
import com.financeapi.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public List<ExpenseResponseDTO> findAll() {
        return expenseRepository.findAll()
                .stream()
                .map(ExpenseResponseDTO::fromEntity)
                .toList();
    }

    public ExpenseResponseDTO findById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException(id));
        return ExpenseResponseDTO.fromEntity(expense);
    }

    public List<ExpenseResponseDTO> findByCategory(Category category) {
        return expenseRepository.findByCategory(category)
                .stream()
                .map(ExpenseResponseDTO::fromEntity)
                .toList();
    }

    public List<ExpenseResponseDTO> findByYearAndMonth(int year, int month) {
        return expenseRepository.findByYearAndMonth(year, month)
                .stream()
                .map(ExpenseResponseDTO::fromEntity)
                .toList();
    }

    public List<ExpenseResponseDTO> searchByDescription(String description) {
        return expenseRepository.findByDescriptionContainingIgnoreCase(description)
                .stream()
                .map(ExpenseResponseDTO::fromEntity)
                .toList();
    }

    public MonthlySummaryDTO getMonthlySummary(int year, int month) {
        List<Expense> expenses = expenseRepository.findByYearAndMonth(year, month);
        BigDecimal total = expenseRepository.sumByYearAndMonth(year, month);
        List<Object[]> rawByCategory = expenseRepository.sumByCategoryAndYearAndMonth(year, month);

        Map<Category, BigDecimal> byCategory = new EnumMap<>(Category.class);
        for (Object[] row : rawByCategory) {
            byCategory.put((Category) row[0], (BigDecimal) row[1]);
        }

        return new MonthlySummaryDTO(year, month, total, expenses.size(), byCategory);
    }

    public ExpenseResponseDTO create(ExpenseRequestDTO dto) {
        Expense expense = Expense.builder()
                .description(dto.getDescription())
                .amount(dto.getAmount())
                .category(dto.getCategory())
                .date(dto.getDate())
                .notes(dto.getNotes())
                .build();

        return ExpenseResponseDTO.fromEntity(expenseRepository.save(expense));
    }

    public ExpenseResponseDTO update(Long id, ExpenseRequestDTO dto) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException(id));

        expense.setDescription(dto.getDescription());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory());
        expense.setDate(dto.getDate());
        expense.setNotes(dto.getNotes());

        return ExpenseResponseDTO.fromEntity(expenseRepository.save(expense));
    }

    public void delete(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new ExpenseNotFoundException(id);
        }
        expenseRepository.deleteById(id);
    }
}
