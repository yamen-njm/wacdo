package com.backend.wacdo.service;

import com.backend.wacdo.model.Fonction;
import com.backend.wacdo.repository.FonctionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FonctionService {

    @Autowired
    private FonctionRepository repository;

    public List<Fonction> getAll() {
        return repository.findAll();
    }

    public Optional<Fonction> getById(Integer id) {
        return repository.findById(id);
    }

    public Fonction create(Fonction fonction) {
        return repository.save(fonction);
    }

    public Fonction update(Integer id, Fonction fonction) {
        fonction.setId(id);
        return repository.save(fonction);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
