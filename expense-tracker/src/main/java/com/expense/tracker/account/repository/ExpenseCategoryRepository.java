package com.expense.tracker.account.repository;

import com.expense.tracker.account.entity.Expense;
import com.expense.tracker.account.entity.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategory, Long> {

    @Query("select  t from ExpenseCategory t where t.id = :categoryId and t.active= 'Y'")
    Optional<ExpenseCategory> findByCategoryId(Long categoryId);
}
