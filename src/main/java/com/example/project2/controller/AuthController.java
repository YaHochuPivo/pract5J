package com.example.project2.controller;

import com.example.project2.model.AppUser;
import com.example.project2.repository.AppUserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new AppUser());
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@Valid @ModelAttribute("user") AppUser user, BindingResult br, Model model) {
        if (br.hasErrors() || user.getPasswordHash() == null || user.getPasswordHash().length() < 8 ||
                !user.getPasswordHash().matches(".*[!@#$%^&*()_+=-].*")) {
            model.addAttribute("error", "Пароль должен быть не менее 8 символов и содержать спецсимвол");
            return "register";
        }
        
        if (repository.findByUsername(user.getUsername()).isPresent()) {
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return "register";
        }
        
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        if (user.getRole() == null || user.getRole().isBlank()) user.setRole("STUDENT");
        repository.save(user);
        return "redirect:/login";
    }
}


