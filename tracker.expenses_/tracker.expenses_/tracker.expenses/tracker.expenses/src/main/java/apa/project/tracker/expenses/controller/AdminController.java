package apa.project.tracker.expenses.controller;

import apa.project.tracker.expenses.model.Admin;
import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.TransactionHistory;
import apa.project.tracker.expenses.model.User;
import apa.project.tracker.expenses.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    @GetMapping("/view")
    public String viewDashboard(HttpSession session, Model model) {
        Admin admin = (Admin) session.getAttribute("user");
        if (admin == null) {
            return "redirect:/login";
        }
        List<TransactionHistory> allHistory = adminService.getAllUsers();
        model.addAttribute("admin", admin);
        model.addAttribute("allHistory", allHistory);
        return "Admin/dashboard";
    }
}