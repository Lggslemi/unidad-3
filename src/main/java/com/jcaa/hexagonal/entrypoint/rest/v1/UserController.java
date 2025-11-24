package com.jcaa.hexagonal.entrypoint.rest.v1;

import com.jcaa.hexagonal.adapter.databases.sql.entity.UserEntity;
import com.jcaa.hexagonal.core.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService s){ this.userService = s; }

    @GetMapping("/me")
    public ResponseEntity<?> miPerfil(Authentication auth){
        if(auth == null) return ResponseEntity.status(401).body("No autenticado");
        String id = auth.getName();
        var opt = userService.buscarPorId(id);
        if(opt.isEmpty()) return ResponseEntity.status(404).body("Usuario no encontrado");
        var u = opt.get();
        u.setPassword(null);
        return ResponseEntity.ok(u);
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>> listar(){
        var lista = userService.listarTodos();
        lista.forEach(u -> u.setPassword(null));
        return ResponseEntity.ok(lista);
    }
}
