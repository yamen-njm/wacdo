package com.backend.wacdo.controller;

import com.backend.wacdo.model.Collaborateur;
import com.backend.wacdo.service.CollaborateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/collaborateurs")
public class CollaborateurController {

    @Autowired
    private CollaborateurService service;

    @GetMapping
    public List<Collaborateur> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Collaborateur> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Collaborateur> create(@RequestBody Collaborateur collaborateur) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(collaborateur));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Collaborateur> update(@PathVariable Long id, @RequestBody Collaborateur collaborateur) {
        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(service.update(id, collaborateur));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
