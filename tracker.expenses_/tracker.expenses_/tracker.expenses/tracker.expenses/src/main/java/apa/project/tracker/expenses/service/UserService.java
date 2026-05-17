package apa.project.tracker.expenses.service;

import apa.project.tracker.expenses.DTO.ExpenseDTO;
import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.TransactionHistory;
import apa.project.tracker.expenses.model.User;
import apa.project.tracker.expenses.repository.ExpenseRepository;
import apa.project.tracker.expenses.repository.TransactionHistoryRepository;
import apa.project.tracker.expenses.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepo;
    private ExpenseRepository expenseRepo;
    private TransactionHistoryRepository historyRepo;
//----------------CONSTRUCTOR:---------------------------------
    public UserService(UserRepository userRepo, ExpenseRepository expenseRepo , TransactionHistoryRepository historyRepo){
        this.userRepo=userRepo;
        this.expenseRepo=expenseRepo;
        this.historyRepo=historyRepo;
    }

//---------------save addedd expense-------------------
    public boolean save(@NotNull ExpenseDTO expenseDTO , HttpSession session) {
        List<Expense> expenses = expenseRepo.findByUser(((User)session.getAttribute("user")));
        for (Expense e : expenses) {
            if (e.getDescription() != null && e.getDescription().equals(expenseDTO.getDescription()))
                if (e.getAmount() == expenseDTO.getAmount()) {
                    return false; //expense is already added!
                }
        }
        Expense expense = new Expense(expenseDTO, session);// creating expense object
        ((User)session.getAttribute("user")).addExpense(expense);//expense added to the array list of user object
        savingHistory(((User)session.getAttribute("user")),
                "ADD_EXPENSE",
                "User",
                "user:"+((User)session.getAttribute("user")).getUsername()+" added new expenses at: "+expense.getCreatedAt());
        expenseRepo.save(expense);//save expense at DB
        return true;
    }
//-----------------get expenses of logged user----------------
    /*public List<Expense> getUserExpenses(User user) {
        return user.getExpenses();
    }
    public Expense getById(Long id) {
        return expenseRepo.findById(id).orElse(null);
    }*/
//----------------Saving transactions-----------
    private void savingHistory(User user,String action, String entityType, String details ){
        TransactionHistory history = new TransactionHistory(
                user,
                action,
                entityType,
                details
                );
        historyRepo.save(history);
        user.addTransacition(history);
    }
//-------------------Edit expense------------------------------
    public boolean update(Long oldExpenseId, Expense updatedExpense, HttpSession session) {
        Optional<Expense> existing = expenseRepo.findById(oldExpenseId);
        if(existing.isEmpty()){return false;}
        Expense oldExpense=existing.get();
        oldExpense.setCategory(updatedExpense.getCategory());
        oldExpense.setAmount(updatedExpense.getAmount());
        oldExpense.setCategory(updatedExpense.getCategory());
        oldExpense.setExpenseDate(updatedExpense.getExpenseDate());
        oldExpense.setDescription(updatedExpense.getDescription());
        expenseRepo.save(oldExpense);
        ((User)session.getAttribute("user")).editExpense(oldExpense.getId(),oldExpense);
        savingHistory(((User)session.getAttribute("user")),
                "Updated_EXPENSE",
                "User",
                "user:"+((User)session.getAttribute("user")).getUsername()+" updated new expenses at: "+oldExpense.getCreatedAt()
        );
        return true;
    }
//--------------------Delete expense----------------------------
    @PostMapping("/profiles/delete/{id}")
    public boolean delete(Long id,User user) {
        Optional<Expense> expense = expenseRepo.findById(id);
        if(expense.isEmpty()){return false;}
        Expense e=expense.get();
        user.removeExpense(e.getId());
        expenseRepo.delete(e);
        savingHistory(user,
                "DELETED_EXPENSE",
                "User",
                "user:"+user.getUsername()+" deleted an expenses at: "+e.getCreatedAt());
        return true;
    }
//----------------------view history-----------------
    public List<TransactionHistory> getAllHistory(User user){
        return user.getHistory();
    }

}
