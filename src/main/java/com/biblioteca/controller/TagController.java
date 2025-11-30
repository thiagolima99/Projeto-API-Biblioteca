package com.biblioteca.controller;

import com.biblioteca.model.Tag;
import com.biblioteca.repository.TagRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {

    private final TagRepository repository;

    public TagController(TagRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Tag> criar(@RequestBody Tag tag) {
        return ResponseEntity.ok(repository.save(tag));
    }

    @GetMapping
    public ResponseEntity<List<Tag>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tag> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tag> atualizar(@PathVariable Long id, @RequestBody Tag tag) {
        return repository.findById(id).map(existe -> {
            existe.setNome(tag.getNome());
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