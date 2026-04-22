package com.financeapi.exception;

public class ExpenseNotFoundException extends RuntimeException {

    public ExpenseNotFoundException(Long id) {
        super("Gasto com ID " + id + " não encontrado.");
    }
}
