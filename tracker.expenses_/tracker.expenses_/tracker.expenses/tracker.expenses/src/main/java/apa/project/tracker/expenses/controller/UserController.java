package apa.project.tracker.expenses.controller;

import apa.project.tracker.expenses.DTO.ExpenseDTO;
import apa.project.tracker.expenses.model.Expense;
import apa.project.tracker.expenses.model.TransactionHistory;
import apa.project.tracker.expenses.model.User;
import apa.project.tracker.expenses.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/profiles")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

//---------------HANDLES VIEWING OF PROFILE-------------------------
    @GetMapping("/view")
    String viewProfilePage(HttpSession session , Model model){
        User user =(User) session.getAttribute("user");
        if(user == null){
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "user/profile";
    }

    @GetMapping("/AddExpenses")
    String viewAddExpensePage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        model.addAttribute("expenseDTO", new apa.project.tracker.expenses.DTO.ExpenseDTO());
        return "user/AddExpenses";
    }
//-------------------HANDLES ADDED  EXPENSE---------------------------
    @PostMapping("/AddExpense")
    String addExpense(@ModelAttribute ExpenseDTO e , HttpSession session , Model model){
        User user =(User) session.getAttribute("user");
        if(user == null){
            return "redirect:/login";
        }
        boolean saved = userService.save(e,session);
        if(saved == false){
            model.addAttribute("error", "Expense is already added");
        } else {
            model.addAttribute("message","Expense added successfully");
        }
        model.addAttribute("expenseDTO", e);
        return "user/AddExpenses";
    }

    @GetMapping("/EditExpenses/{id}")
    public String viewEditExpensePage(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        // Find the expense to edit
        Expense expense = user.getExpenses().stream()
                .filter(ex -> ex.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (expense == null) return "redirect:/profiles/view";
        
        model.addAttribute("expense", expense);
        return "user/EditExpenses";
    }
//-------------------HANDLES EDITING OF  EXPENSE---------------------------
    @PostMapping("/EditExpenses/{id}")
    public String updateExpense(@PathVariable Long id,
                                @ModelAttribute Expense updatedExpense,
                                HttpSession session ,Model model) {

        User user = (User)session.getAttribute("user");
        if (user == null) return "redirect:/login";
        userService.update(id, updatedExpense ,session);
        model.addAttribute("message","edited successfully");
        model.addAttribute("expense", updatedExpense);
        return "user/EditExpenses";
    }
//-------------------HANDLES DELETION OF  EXPENSE---------------------------
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id,
                                HttpSession session ,Model model) {

        User user = (User)session.getAttribute("user");
        if (user == null) return "redirect:/login";
        userService.delete(id ,user);
        return "redirect:/profiles/view";
    }

    /*@GetMapping("/expenses/delete/{id}")
    public String deleteExpense(@PathVariable Long id,
                                HttpSession session) {

        User user = getSessionUser(session);
        if (user == null) return "redirect:/login";

        expenseService.delete(id);
        return "redirect:/expenses";
    }*/
//-------------------HANDLES VIEWING OF  HISTORY---------------------------
    @GetMapping("/History")
    String viewHistory(HttpSession session , Model model){
        User user =(User) session.getAttribute("user");
        if(user == null){
            return "redirect:/login";
        }
        List< TransactionHistory> history=userService.getAllHistory(user);
        model.addAttribute("allHistory",history);
        return "user/History";
    }
}
