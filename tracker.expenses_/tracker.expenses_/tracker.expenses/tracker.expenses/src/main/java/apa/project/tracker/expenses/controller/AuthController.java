package apa.project.tracker.expenses.controller;

import apa.project.tracker.expenses.DTO.LoginDTO;
import apa.project.tracker.expenses.DTO.RegisterDTO;
import apa.project.tracker.expenses.model.Admin;
import apa.project.tracker.expenses.model.GeneralUser;
import apa.project.tracker.expenses.model.User;
import apa.project.tracker.expenses.service.AdminService;
import apa.project.tracker.expenses.service.AllUserService;
import apa.project.tracker.expenses.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final AllUserService allUserService;
    private final AdminService adminService;
    private final UserService userService;

    public AuthController(AdminService adminService, AllUserService allUserService, UserService userService) {
        this.adminService = adminService;
        this.allUserService = allUserService;
        this.userService = userService;
    }

    @GetMapping("/")
    public String viewIndexForm() {
        return "index";
    }

    // -------------------LOGIN:---------------------
    // get request
    @GetMapping("/login")
    public String viewLoginForm() {
        return "login";
    }

    // post request (submit bottom)
    @PostMapping("/login")
    public String login(@ModelAttribute LoginDTO loginDTO, HttpSession session, Model model) {

        // Check admin first
        Admin admin =(Admin) allUserService.login(loginDTO);
        if (admin != null) {
            session.setAttribute("user", admin);
            return "redirect:/admin/view"; // ✅ goes to AdminController
        }

        // Then check regular user
        User user =(User) allUserService.login(loginDTO);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/profiles/view"; // ✅ goes to UserController
        }

        model.addAttribute("error", "Invalid credentials");
        return "login";
    }

    // ---------------------------REGISTER:----------------------
    // get request
    @GetMapping("/register")
    public String viewRegisterForm() {
        return "register";
    }

    // post request (submit bottom)
    @PostMapping("/register")
    public String registerUser(@ModelAttribute RegisterDTO data,
            Model model,
            HttpSession session) {
        GeneralUser user = allUserService.createUser(data);
        if (user == null) {
            model.addAttribute("error", "Email is already in use");
            return "register";
        } else if ("DUPLICATE_USERNAME".equals(user.getUsername())) {
            model.addAttribute("error", "Username is already in use");
            return "register";
        } else {
            session.setAttribute("user", user);
            return "redirect:/login";
        }
    }

    // ------------------------LOG OUT----------------------------
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

}