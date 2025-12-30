package com.expense.tracker.account.repository;

import com.expense.tracker.account.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("select t from Expense t where t.active = 'Y' and t.user.id = :userId")
    List<Expense> findActiveExpenses(Long userId);

    @Query("select t from Expense t where t.active = 'Y' and t.user.id = :userId and t.id = :expenseId")
    Optional<Expense> findActiveExpense(Long expenseId, Long userId);
}
