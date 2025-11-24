package com.jcaa.hexagonal.core.service;

import com.jcaa.hexagonal.adapter.databases.sql.entity.UserEntity;
import com.jcaa.hexagonal.adapter.databases.sql.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public UserEntity crearUsuario(UserEntity u){
        u.setPassword(encoder.encode(u.getPassword()));
        return repo.save(u);
    }

    public Optional<UserEntity> buscarPorEmail(String email){
        return repo.findByEmail(email);
    }

    public Optional<UserEntity> buscarPorId(String id){
        return repo.findById(id);
    }

    public boolean verificarPassword(String raw, String hash){
        return encoder.matches(raw, hash);
    }

    public List<UserEntity> listarTodos(){
        return repo.findAll();
    }
}
