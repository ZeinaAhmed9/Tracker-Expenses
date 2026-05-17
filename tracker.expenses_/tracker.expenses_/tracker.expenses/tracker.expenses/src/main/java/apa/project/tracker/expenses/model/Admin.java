package apa.project.tracker.expenses.model;

import apa.project.tracker.expenses.DTO.RegisterDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import java.util.ArrayList;

@Entity
@Table(name="admin")
@PrimaryKeyJoinColumn(name = "id")   // links to allusers.id
public class Admin extends GeneralUser {
    //@OneToMany(mappedBy="admin")
    //private ArrayList<TransactionHistory> transactions =new ArrayList<>();

//-------------------------Constructor:--------------------------
    public Admin(){
    }
    public Admin(String email,String password, String role, String username) {
        super(email, password, role, username);
        //this.transactions = transactions;
    }

    public Admin(RegisterDTO form){
        super(form);
    }


}
