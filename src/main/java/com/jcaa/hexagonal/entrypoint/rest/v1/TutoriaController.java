package com.jcaa.hexagonal.entrypoint.rest.v1;

import com.jcaa.hexagonal.adapter.databases.sql.entity.TutoriaEntity;
import com.jcaa.hexagonal.core.service.TutoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/tutorias")
public class TutoriaController {
    private final TutoriaService service;

    public TutoriaController(TutoriaService s){ this.service = s; }

    @GetMapping
    public ResponseEntity<List<TutoriaEntity>> listar(){ return ResponseEntity.ok(service.listar()); }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable String id){
        Optional<TutoriaEntity> opt = service.buscarPorId(id);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        } else {
            return ResponseEntity.status(404).body(Map.of("error","No encontrado"));
        }
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody TutoriaEntity t){
        return ResponseEntity.ok(service.crearTutoria(t));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable String id){
        service.eliminar(id);
        return ResponseEntity.ok(Map.of("ok",true));
    }
}
