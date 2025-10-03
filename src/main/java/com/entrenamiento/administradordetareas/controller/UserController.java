package com.entrenamiento.administradordetareas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.entrenamiento.administradordetareas.model.User;
import com.entrenamiento.administradordetareas.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@Controller
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/")
    public String getHome() {
        return "index.html";
    }
    

    @GetMapping("/users")
    public List<User> listaUser(){
        return userService.listar();
    }

    @PostMapping("/register")
    public void registrarUsuario(@RequestBody User user) {
        if (user == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");            
        }else if (user.getUserName() == null || user.getUserName().isEmpty()) {
            throw new IllegalArgumentException("El nombre de usuario no puede ser nulo o vacío");
        }else if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("El email no puede ser nulo o vacío");
        }
     userService.registrarUsuario(user);       
    }
    

    

}
