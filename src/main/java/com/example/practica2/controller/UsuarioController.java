package com.example.practica2.controller;

import com.example.practica2.persistence.entity.UserEntity;
import com.example.practica2.persistence.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UsuarioController {

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/user/list")
    public String listUsers(Model model) {
        List<UserEntity> users = userRepo.findAll();
        model.addAttribute("users", users);
        return "userList";
    }
}
