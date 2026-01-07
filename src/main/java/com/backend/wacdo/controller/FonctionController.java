package com.backend.wacdo.controller;

import com.backend.wacdo.model.Fonction;
import com.backend.wacdo.service.FonctionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fonctions")
public class FonctionController {

    @Autowired
    private FonctionService service;

    @GetMapping
    public List<Fonction> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fonction> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Fonction> create(@RequestBody Fonction fonction) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(fonction));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fonction> update(@PathVariable Integer id, @RequestBody Fonction fonction) {
        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(service.update(id, fonction));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
