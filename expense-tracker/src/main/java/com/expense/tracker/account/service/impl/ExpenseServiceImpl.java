package com.expense.tracker.account.service.impl;

import com.expense.tracker.account.dto.ExpenseRequestDTO;
import com.expense.tracker.account.dto.ExpenseResponseDTO;
import com.expense.tracker.account.entity.Expense;
import com.expense.tracker.account.entity.ExpenseCategory;
import com.expense.tracker.account.mapper.ExpenseMapper;
import com.expense.tracker.account.repository.ExpenseCategoryRepository;
import com.expense.tracker.account.repository.ExpenseRepository;
import com.expense.tracker.account.service.ExpenseService;
import com.expense.tracker.builder.ResponseMsg;
import com.expense.tracker.constant.MsgConstant;
import com.expense.tracker.dto.ServerResponse;
import com.expense.tracker.exception.InvalidDataException;
import com.expense.tracker.user.entity.UserEntity;
import com.expense.tracker.user.repository.UserRepository;
import com.expense.tracker.user.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;
    @Autowired
    private ExpenseCategoryRepository expenseCategoryRepository;
    @Autowired
    private AuthService authService;
    @Autowired
    private UserRepository userRepository;

    @Override
    public ServerResponse save(ExpenseRequestDTO expenseRequestDTO) {
        Optional<ExpenseCategory> expenseCategoryOptional = expenseCategoryRepository.findByCategoryId(expenseRequestDTO.getCategoryId());

        if (expenseCategoryOptional.isEmpty()) {
            throw new InvalidDataException(MsgConstant.Expense.INVALID_CATEGORY);
        }

        UserEntity user = authService.getLoggedInUser();
        Expense expense = ExpenseMapper.mapToUserExpense(expenseRequestDTO, user);

        expenseRepository.save(expense);

        return ResponseMsg.success(MsgConstant.Expense.SUCCESS);
    }

    @Override
    public ServerResponse findExpenses() {
        UserEntity user = authService.getLoggedInUser();
        List<Expense> expenseList = expenseRepository.findActiveExpenses(user.getId());

        List<ExpenseResponseDTO> expenseResponseDTOList = expenseList.stream()
                .map(ExpenseMapper::mapToExpenseResponse)
                .toList();

        return ResponseMsg.success(expenseResponseDTOList, MsgConstant.Expense.EXPENSE_INFO);
    }

    @Override
    public ServerResponse findExpenseInfo(Long expenseId) {
        UserEntity user = authService.getLoggedInUser();

        Optional<Expense> optionalExpense = expenseRepository.findActiveExpense(expenseId, user.getId());

        if (optionalExpense.isEmpty()) {
            throw new InvalidDataException(MsgConstant.Expense.INVALID_EXPENSE);
        }

        ExpenseResponseDTO expenseResponseDTO = ExpenseMapper.mapToExpenseResponse(optionalExpense.get());

        return ResponseMsg.success(expenseResponseDTO, MsgConstant.Expense.EXPENSE_INFO);
    }

    @Override
    public ServerResponse deleteExpense(Long expenseId) {
        UserEntity user = authService.getLoggedInUser();

        Optional<Expense> optionalExpense = expenseRepository.findActiveExpense(expenseId, user.getId());

        if (optionalExpense.isEmpty()) {
            throw new InvalidDataException(MsgConstant.Expense.INVALID_EXPENSE);
        }

        Expense expense = optionalExpense.get();
        expense.setActive('N');
        expenseRepository.save(expense);

        return ResponseMsg.success(MsgConstant.Expense.EXPENSE_DELETE);
    }
}
