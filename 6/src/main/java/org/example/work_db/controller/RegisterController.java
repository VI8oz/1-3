package org.example.work_db.controller;

import org.example.work_db.model.User;
import org.example.work_db.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        try {
            userService.createUser(user);
            model.addAttribute("successMessage", "Пользователь «" + user.getLogin() + "» успешно зарегистрирован!");
            model.addAttribute("user", new User());
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Ошибка: email «" + user.getMail() + "» уже занят.");
            model.addAttribute("user", user);
        }
        return "register";
    }
}
