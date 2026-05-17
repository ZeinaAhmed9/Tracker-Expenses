package apa.project.tracker.expenses.repository;

import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Repository for `User` entity — expense queries are in `ExpenseRepository`
}
