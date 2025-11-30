package com.biblioteca.controller;

import com.biblioteca.model.Editora;
import com.biblioteca.repository.EditoraRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/editoras")
public class EditoraController {

    private final EditoraRepository repository;

    public EditoraController(EditoraRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Editora> criar(@RequestBody Editora editora) {
        return ResponseEntity.ok(repository.save(editora));
    }

    @GetMapping
    public ResponseEntity<List<Editora>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Editora> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Editora> atualizar(@PathVariable Long id, @RequestBody Editora editora) {
        return repository.findById(id).map(existe -> {
            existe.setNome(editora.getNome());
            existe.setEndereco(editora.getEndereco());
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