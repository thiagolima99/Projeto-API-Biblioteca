package com.biblioteca.controller;

import com.biblioteca.model.Exemplar;
import com.biblioteca.repository.ExemplarRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exemplares")
public class ExemplarController {

    private final ExemplarRepository repository;

    public ExemplarController(ExemplarRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Exemplar> criar(@RequestBody Exemplar exemplar) {
        return ResponseEntity.ok(repository.save(exemplar));
    }

    @GetMapping
    public ResponseEntity<List<Exemplar>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exemplar> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exemplar> atualizar(@PathVariable Long id, @RequestBody Exemplar exemplar) {
        return repository.findById(id).map(existe -> {
            existe.setNome(exemplar.getNome());
            existe.setLivro(exemplar.getLivro());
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
