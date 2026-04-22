package com.financeapi.service;

import com.financeapi.dto.ExpenseRequestDTO;
import com.financeapi.dto.ExpenseResponseDTO;
import com.financeapi.exception.ExpenseNotFoundException;
import com.financeapi.model.Category;
import com.financeapi.model.Expense;
import com.financeapi.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseService expenseService;

    private Expense expense;
    private ExpenseRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        expense = Expense.builder()
                .id(1L)
                .description("Mercado")
                .amount(new BigDecimal("150.00"))
                .category(Category.ALIMENTACAO)
                .date(LocalDate.now())
                .build();

        requestDTO = new ExpenseRequestDTO();
        requestDTO.setDescription("Mercado");
        requestDTO.setAmount(new BigDecimal("150.00"));
        requestDTO.setCategory(Category.ALIMENTACAO);
        requestDTO.setDate(LocalDate.now());
    }

    @Test
    @DisplayName("Deve retornar todos os gastos")
    void findAll_shouldReturnAllExpenses() {
        when(expenseRepository.findAll()).thenReturn(List.of(expense));

        List<ExpenseResponseDTO> result = expenseService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDescription()).isEqualTo("Mercado");
    }

    @Test
    @DisplayName("Deve retornar um gasto pelo ID")
    void findById_shouldReturnExpense_whenExists() {
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense));

        ExpenseResponseDTO result = expenseService.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getAmount()).isEqualByComparingTo("150.00");
    }

    @Test
    @DisplayName("Deve lançar exceção quando gasto não for encontrado")
    void findById_shouldThrowException_whenNotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> expenseService.findById(99L))
                .isInstanceOf(ExpenseNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Deve criar um novo gasto com sucesso")
    void create_shouldSaveAndReturnExpense() {
        when(expenseRepository.save(any(Expense.class))).thenReturn(expense);

        ExpenseResponseDTO result = expenseService.create(requestDTO);

        assertThat(result.getDescription()).isEqualTo("Mercado");
        assertThat(result.getCategory()).isEqualTo(Category.ALIMENTACAO);
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }

    @Test
    @DisplayName("Deve deletar um gasto existente")
    void delete_shouldCallRepository_whenExpenseExists() {
        when(expenseRepository.existsById(1L)).thenReturn(true);

        expenseService.delete(1L);

        verify(expenseRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar gasto inexistente")
    void delete_shouldThrowException_whenNotFound() {
        when(expenseRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> expenseService.delete(99L))
                .isInstanceOf(ExpenseNotFoundException.class);
    }
}
