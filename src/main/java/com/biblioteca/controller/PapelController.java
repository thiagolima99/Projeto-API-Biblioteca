package com.biblioteca.controller;

import com.biblioteca.model.Papel;
import com.biblioteca.repository.PapelRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/papeis")
public class PapelController {

    private final PapelRepository repository;

    public PapelController(PapelRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Papel> criar(@RequestBody Papel papel) {
        return ResponseEntity.ok(repository.save(papel));
    }

    @GetMapping
    public ResponseEntity<List<Papel>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Papel> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Papel> atualizar(@PathVariable Long id, @RequestBody Papel papel) {
        return repository.findById(id).map(existe -> {
            existe.setNome(papel.getNome());
            return ResponseEntity.ok(repository.save(existe));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
