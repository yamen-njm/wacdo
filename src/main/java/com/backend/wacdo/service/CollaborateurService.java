package com.backend.wacdo.service;

import com.backend.wacdo.model.Collaborateur;
import com.backend.wacdo.repository.CollaborateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CollaborateurService {

    @Autowired
    private CollaborateurRepository repository;

    public List<Collaborateur> getAll() {
        return repository.findAll();
    }

    public Optional<Collaborateur> getById(Long id) {
        return repository.findById(id);
    }

    public Collaborateur create(Collaborateur collaborateur) {
        return repository.save(collaborateur);
    }

    public Collaborateur update(Long id, Collaborateur collaborateur) {
        collaborateur.setId(id);
        return repository.save(collaborateur);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
