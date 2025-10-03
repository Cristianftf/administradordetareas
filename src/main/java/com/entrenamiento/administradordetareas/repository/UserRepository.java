package com.entrenamiento.administradordetareas.repository;

import java.util.List;
import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entrenamiento.administradordetareas.model.User;


@Repository
public interface UserRepository extends JpaRepository<User,Integer>{
    Optional<User> findById(int id);
    Optional<User> findByUsername(String name);
    List<User> findByEmail(String email);

}
