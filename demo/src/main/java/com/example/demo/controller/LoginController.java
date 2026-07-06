package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@Controller
public class LoginController {
    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    // Home Page
    @GetMapping("/")
    public String home() {
        return "login";
    }

    // Register Page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Save User
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        userService.registerUser(user);

        return "redirect:/";
    }

    // Login
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
            @RequestParam String password,
            Model model) {

        boolean isValid = userService.loginUser(username, password);

        if (isValid) {
            model.addAttribute("username", username);
            return "dashboard";
        }

        model.addAttribute("error", "Invalid Username or Password");
        return "login";
    }

    // View Users
    @GetMapping("/users")
    public String viewUsers(Model model) {

        List<User> users = userService.getAllUsers();

        model.addAttribute("users", users);

        return "users";
    }

    // Open Edit Page
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {

        User user = userService.getUserById(id);

        model.addAttribute("user", user);

        return "edit-user";
    }

    // Update User
    @PostMapping("/update")
    public String updateUser(@ModelAttribute User user) {

        userService.updateUser(user);

        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "redirect:/users";
    }

}