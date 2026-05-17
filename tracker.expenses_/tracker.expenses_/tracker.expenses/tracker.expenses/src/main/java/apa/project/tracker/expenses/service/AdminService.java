package apa.project.tracker.expenses.service;

import apa.project.tracker.expenses.model.Admin;
import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.TransactionHistory;
import apa.project.tracker.expenses.model.User;
import apa.project.tracker.expenses.repository.ExpenseRepository;
import apa.project.tracker.expenses.repository.TransactionHistoryRepository;
import apa.project.tracker.expenses.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.net.http.HttpClient;
import java.util.List;

@Service
public class AdminService {

    private final TransactionHistoryRepository historyRepo;

    public AdminService(TransactionHistoryRepository historyRepo) {
        this.historyRepo=historyRepo;
    }

    public List<TransactionHistory> getAllUsers(){
       return historyRepo.findAll();
    }
}