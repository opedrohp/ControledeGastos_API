package com.financeapi.controller;

import com.financeapi.dto.ExpenseRequestDTO;
import com.financeapi.dto.ExpenseResponseDTO;
import com.financeapi.dto.MonthlySummaryDTO;
import com.financeapi.model.Category;
import com.financeapi.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    // GET /api/expenses → lista todos os gastos
    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> findAll() {
        return ResponseEntity.ok(expenseService.findAll());
    }

    // GET /api/expenses/{id} → busca por ID
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.findById(id));
    }

    // GET /api/expenses/category/{category} → filtra por categoria
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ExpenseResponseDTO>> findByCategory(@PathVariable Category category) {
        return ResponseEntity.ok(expenseService.findByCategory(category));
    }

    // GET /api/expenses/month?year=2024&month=5 → filtra por mês/ano
    @GetMapping("/month")
    public ResponseEntity<List<ExpenseResponseDTO>> findByMonth(
            @RequestParam int year,
            @RequestParam int month) {
        return ResponseEntity.ok(expenseService.findByYearAndMonth(year, month));
    }

    // GET /api/expenses/search?description=mercado → busca por descrição
    @GetMapping("/search")
    public ResponseEntity<List<ExpenseResponseDTO>> search(@RequestParam String description) {
        return ResponseEntity.ok(expenseService.searchByDescription(description));
    }

    // GET /api/expenses/summary?year=2024&month=5 → resumo mensal
    @GetMapping("/summary")
    public ResponseEntity<MonthlySummaryDTO> getMonthlySummary(
            @RequestParam int year,
            @RequestParam int month) {
        return ResponseEntity.ok(expenseService.getMonthlySummary(year, month));
    }

    // POST /api/expenses → cria um novo gasto
    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> create(@RequestBody @Valid ExpenseRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.create(dto));
    }

    // PUT /api/expenses/{id} → atualiza um gasto existente
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> update(
            @PathVariable Long id,
            @RequestBody @Valid ExpenseRequestDTO dto) {
        return ResponseEntity.ok(expenseService.update(id, dto));
    }

    // DELETE /api/expenses/{id} → remove um gasto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        expenseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
