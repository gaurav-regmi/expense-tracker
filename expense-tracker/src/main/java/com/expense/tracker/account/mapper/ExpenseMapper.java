package com.expense.tracker.account.mapper;

import com.expense.tracker.account.dto.ExpenseRequestDTO;
import com.expense.tracker.account.dto.ExpenseResponseDTO;
import com.expense.tracker.account.entity.Expense;
import com.expense.tracker.user.entity.UserEntity;

public class ExpenseMapper {
    public static Expense mapToUserExpense(ExpenseRequestDTO expenseRequestDTO, UserEntity user) {
        Expense expense = new Expense();
        expense.setExpense(expenseRequestDTO.getExpense());
        expense.setDescription(expenseRequestDTO.getDescription());
        expense.setAmount(expenseRequestDTO.getAmount());
        expense.setActive('Y');
        expense.setUser(user);
        expense.setExpenseCategory(expense.getExpenseCategory());

        return expense;
    }

    public static ExpenseResponseDTO mapToExpenseResponse(Expense expense) {
        ExpenseResponseDTO expenseResponseDTO = new ExpenseResponseDTO();
        expenseResponseDTO.setExpense(expense.getExpense());
        expenseResponseDTO.setDescription(expense.getDescription());
        expenseResponseDTO.setAmount(expense.getAmount());
        expenseResponseDTO.setCategory(expense.getExpenseCategory().getName());

        return expenseResponseDTO;
    }
}
