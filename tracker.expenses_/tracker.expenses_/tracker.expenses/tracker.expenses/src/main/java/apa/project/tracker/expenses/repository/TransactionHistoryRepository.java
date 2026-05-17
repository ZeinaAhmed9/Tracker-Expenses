package apa.project.tracker.expenses.repository;

import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.TransactionHistory;
import apa.project.tracker.expenses.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
}
