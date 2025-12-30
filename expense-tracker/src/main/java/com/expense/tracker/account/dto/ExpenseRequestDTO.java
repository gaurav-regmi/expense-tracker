package com.expense.tracker.account.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ExpenseRequestDTO {
    private String expense;
    private String description;
    private BigDecimal amount;
    private Long categoryId;
}
