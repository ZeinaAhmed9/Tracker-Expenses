package apa.project.tracker.expenses.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginDTO {
    @NotBlank
    @Size(max=60)
    @Email
    private String email;

    @NotBlank
    @Size(min=8,max=15)
    private String password;

    //----------------------Getters & Setters:------------------

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email.replaceAll(" ","");
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password.trim();
    }
}
