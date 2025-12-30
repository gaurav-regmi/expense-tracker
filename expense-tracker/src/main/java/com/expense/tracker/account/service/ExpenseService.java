package com.expense.tracker.account.service;

import com.expense.tracker.account.dto.ExpenseRequestDTO;
import com.expense.tracker.dto.ServerResponse;

public interface ExpenseService {
    ServerResponse save(ExpenseRequestDTO expense);

    ServerResponse findExpenses();

    ServerResponse findExpenseInfo(Long expenseId);

    ServerResponse deleteExpense(Long expenseId);
}
