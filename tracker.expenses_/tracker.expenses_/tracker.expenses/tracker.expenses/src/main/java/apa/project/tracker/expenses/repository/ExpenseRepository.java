package apa.project.tracker.expenses.repository;

import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser(User user);
    List<Expense> findByUserAndCategory(User user, String category);
    List<Expense> findByUserAndExpenseDate(User user, LocalDate date);

}
