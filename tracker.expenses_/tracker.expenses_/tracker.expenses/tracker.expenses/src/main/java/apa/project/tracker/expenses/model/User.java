package apa.project.tracker.expenses.model;

import apa.project.tracker.expenses.DTO.RegisterDTO;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "users")
@PrimaryKeyJoinColumn(name = "id")
public class User extends GeneralUser {

    @Column(updatable = false)
    private LocalDate createdAt;

    @Column(updatable = true)
    private double budget;

    @OneToMany(mappedBy="user", fetch = FetchType.EAGER)
    private List<Expense> expenses = new ArrayList<>();

    @OneToMany(mappedBy="user", fetch = FetchType.EAGER)
    private List<TransactionHistory> history = new ArrayList<>();

//-------------------------Constructor:--------------------------

    public User() {
    }

    public User(String email, String password, String role, String username) {
        super(email, password, role, username);
        CreatedAt();
    }
    public User(RegisterDTO form){
        super(form);
        CreatedAt();
    }
//----------------------Getters & Setters:-------------------------
    private void CreatedAt(){
        createdAt=LocalDate.now();
    }
    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }
//--------------Managing expenses-----------------------
    public List<Expense> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<Expense> expenses) {
        this.expenses = expenses;
    }
    public void addExpense(Expense e){
        expenses.add(e);
    }
    public void editExpense(Long expenseId , Expense expense){
        for(Expense e:expenses){
            if(e.getId().equals(expense.getId())){
                e.setCategory(expense.getCategory());
                e.setAmount(expense.getAmount());
                e.setCategory(expense.getCategory());
                e.setExpenseDate(expense.getExpenseDate());
                e.setDescription(expense.getDescription());;
                break;
            }
        }
    }
    public void removeExpense(Long expenseId){
        for(Expense e:expenses){
            if(e.getId()==expenseId){
                expenses.remove(e);
                break;
            }
        }
    }
    public double getTotalExpenses(){
        double sum=0;
        for(Expense e:expenses){
            sum+=e.getAmount();
        }
        return sum;
    }
///------------------Manage history-----------------------
    public List<TransactionHistory> getHistory() {
        return history;
    }

    public void addTransacition(TransactionHistory h){
        history.add(h);
    }

}
