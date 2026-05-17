package apa.project.tracker.expenses.service;

import apa.project.tracker.expenses.DTO.LoginDTO;
import apa.project.tracker.expenses.DTO.RegisterDTO;
import org.springframework.security.crypto.password.PasswordEncoder;
import apa.project.tracker.expenses.model.Admin;
import apa.project.tracker.expenses.model.GeneralUser;
import apa.project.tracker.expenses.model.User;
import apa.project.tracker.expenses.repository.AllUserRepository;
import apa.project.tracker.expenses.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AllUserService {

    @Autowired
    private AllUserRepository allUserRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    AllUserService(AllUserRepository alluserRepo, PasswordEncoder passwordEncoder){
        this.allUserRepo = alluserRepo;
        this.passwordEncoder = passwordEncoder;
    }

//------------------------REGISTER-----------------------
public GeneralUser createUser(RegisterDTO data) {
    Optional<GeneralUser> optUserEmail = allUserRepo.findByEmail(data.getEmail());
    if (optUserEmail.isPresent()) {
        return null;   // email already exists
    }
    
    Optional<GeneralUser> optUserName = allUserRepo.findByUsername(data.getUsername());
    if (optUserName.isPresent()) {
        GeneralUser dummy = new User();
        dummy.setUsername("DUPLICATE_USERNAME");
        return dummy; 
    }

    // Hash the password
    String hashedPassword = passwordEncoder.encode(data.getPassword());
    data.setPassword(hashedPassword);   // replace plain text with hash

    GeneralUser newUser;
    if ("admin".equalsIgnoreCase(data.getRole())) {
        newUser = new Admin(data);
    } else {
        newUser = new User(data);
    }
    return allUserRepo.save(newUser);
}

//-------------------------LOGIN-------------------------
public GeneralUser login(LoginDTO data) {
    Optional<GeneralUser> optUser = allUserRepo.findByEmail(data.getEmail());
    if (optUser.isEmpty()) return null;

    GeneralUser general = optUser.get();
    // Compare raw password with stored hash
    if (passwordEncoder.matches(data.getPassword(), general.getPassword())) {
        return general;
    }
    return null;
}
}
