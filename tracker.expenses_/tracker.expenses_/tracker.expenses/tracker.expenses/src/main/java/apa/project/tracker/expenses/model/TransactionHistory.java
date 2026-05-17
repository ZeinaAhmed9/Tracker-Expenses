package apa.project.tracker.expenses.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "history")
public class TransactionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String action;          // e.g., LOGIN, ADD_EXPENSE, UPDATE_EXPENSE, DELETE_EXPENSE

    @Column(name = "entity_type")
    private String entityType;      // Expense, User

    private String details;         // optional extra info

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

//----------------------------Constructors:-----------------------------
    public TransactionHistory(User user, String action, String entityType, String details) {
        this.user = user;
        this.action = action;
        this.entityType = entityType;
        this.details = details;
        onCreate();
    }

    public TransactionHistory() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

//--------------------Getters and Setters---------------------------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public LocalDateTime getCreatedAt() { return createdAt; }

}
