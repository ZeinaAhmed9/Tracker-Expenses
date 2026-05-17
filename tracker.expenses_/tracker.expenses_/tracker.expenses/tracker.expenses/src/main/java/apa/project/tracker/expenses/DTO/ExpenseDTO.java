package apa.project.tracker.expenses.DTO;


import apa.project.tracker.expenses.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ExpenseDTO {
    @NotBlank
    private double amount;

    @NotBlank
    private String category;

    private String description;

    @NotBlank
    private LocalDate expenseDate;

    //private LocalDate createdAt = LocalDate.now();

//--------------------Getters and Setters:--------------------------------------------


    public LocalDate getExpenseDate() {return expenseDate;}
    public void setExpenseDate(LocalDate expenseDate) {this.expenseDate = expenseDate;}

    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

}
