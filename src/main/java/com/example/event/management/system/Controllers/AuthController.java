package com.example.event.management.system.Controllers;

import com.example.event.management.system.model.User;
import com.example.event.management.system.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    // LOGIN ACTION
    @PostMapping("/login")
    public String login(@ModelAttribute User user, Model model) {

        // FIXED: use email instead of username
        User loggedUser = authService.login(user.getEmail(), user.getPassword());

        if (loggedUser == null) {
            model.addAttribute("error", "Invalid Credentials");
            return "login";
        }

        return "redirect:/";  // Redirect to homepage
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // REGISTER ACTION
    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {

        authService.register(user);

        model.addAttribute("success", "Registration Successful");
        return "login";
    }
}
