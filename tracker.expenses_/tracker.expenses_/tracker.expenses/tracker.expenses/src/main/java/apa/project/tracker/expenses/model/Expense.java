package apa.project.tracker.expenses.model;

import apa.project.tracker.expenses.DTO.ExpenseDTO;
import jakarta.persistence.*;
import apa.project.tracker.expenses.model.User;
import jakarta.servlet.http.HttpSession;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private String category;    // e.g., Food, Transport, Bills

    private String description;

    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;

    @Column(name = "created_at", updatable = false)
    private LocalDate createdAt;

//----------------------Constructor:-----------------------------------------------------

    public Expense(double amount, String category, String description,
                   LocalDate expenseDate,User user)
    {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.expenseDate = expenseDate;
        this.user = user;
        CreatedAT();
    }

    public Expense() {
        // JPA requires a no-arg constructor
    }

    public Expense(ExpenseDTO expense , HttpSession session){
        this.amount = expense.getAmount();
        this.category = expense.getCategory();
        this.description = expense.getDescription();
        this.expenseDate = expense.getExpenseDate();
        this.user = (User)session.getAttribute("user");
        CreatedAT();
    }

//--------------------Getters and Setters:--------------------------------------------

    public Long getId() {
        return id;
    }

    public void CreatedAT(){createdAt=LocalDate.now();}
    public LocalDate getExpenseDate() {return expenseDate;}
    public void setExpenseDate(LocalDate expenseDate) {this.expenseDate = expenseDate;}

    public LocalDate getCreatedAt() {return createdAt;}

    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }//changing amount

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }//changing catogery

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }
}