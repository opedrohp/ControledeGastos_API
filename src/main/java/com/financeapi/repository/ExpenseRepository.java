package com.financeapi.repository;

import com.financeapi.model.Category;
import com.financeapi.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Busca por categoria
    List<Expense> findByCategory(Category category);

    // Busca por período
    List<Expense> findByDateBetweenOrderByDateDesc(LocalDate startDate, LocalDate endDate);

    // Busca por mês e ano
    @Query("SELECT e FROM Expense e WHERE YEAR(e.date) = :year AND MONTH(e.date) = :month ORDER BY e.date DESC")
    List<Expense> findByYearAndMonth(@Param("year") int year, @Param("month") int month);

    // Soma total por mês e ano
    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE YEAR(e.date) = :year AND MONTH(e.date) = :month")
    BigDecimal sumByYearAndMonth(@Param("year") int year, @Param("month") int month);

    // Soma por categoria em um mês/ano
    @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE YEAR(e.date) = :year AND MONTH(e.date) = :month GROUP BY e.category")
    List<Object[]> sumByCategoryAndYearAndMonth(@Param("year") int year, @Param("month") int month);

    // Busca por descrição (busca parcial, case-insensitive)
    List<Expense> findByDescriptionContainingIgnoreCase(String description);
}
