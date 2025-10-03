package com.entrenamiento.administradordetareas.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.entrenamiento.administradordetareas.model.User;
import com.entrenamiento.administradordetareas.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    public List<User> BuscarUsuarioporEmail(String email){
       
     return userRepository.findByEmail(email);      

    }

    public List<User> BuscarUsuarioporId(int id){
       
    return userRepository.findById(id).map(List::of).orElse(List.of());      

    }
    public List<User> BuscarUsuarioporNombre(String name){
       
    return userRepository.findByUsername(name).map(List::of).orElse(List.of());     


    }

    public List<User> listar(){
        return userRepository.findAll();
    }

    public void registrarUsuario(User user){
        userRepository.save(user);
    }
   @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        return new org.springframework.security.core.userdetails.User(
            user.getUserName(),
            user.getPassword(),
            new ArrayList<>()
        );
    }

}
