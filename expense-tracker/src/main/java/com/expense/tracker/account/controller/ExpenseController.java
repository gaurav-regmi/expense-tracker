package com.expense.tracker.account.controller;

import com.expense.tracker.account.dto.ExpenseRequestDTO;
import com.expense.tracker.account.service.ExpenseService;
import com.expense.tracker.builder.ResponseBuilder;
import com.expense.tracker.dto.ServerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/expenses")
    public ResponseEntity<?> get() {
        ServerResponse response = expenseService.findExpenses();
        return ResponseBuilder.response(response);
    }

    @PostMapping("/expenses")
    public ResponseEntity<?> save(@RequestBody ExpenseRequestDTO expense) {
        ServerResponse response = expenseService.save(expense);
        return ResponseBuilder.response(response);
    }

    @GetMapping("/expenses/{id}")
    public ResponseEntity<?> get(@PathVariable("id") Long expenseId) {
        ServerResponse response = expenseService.findExpenseInfo(expenseId);
        return ResponseBuilder.response(response);
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long expenseId) {
        ServerResponse response = expenseService.deleteExpense(expenseId);
        return ResponseBuilder.response(response);
    }
}
