package com.backend.wacdo.service;

import com.backend.wacdo.dto.AffectationDTO;
import com.backend.wacdo.model.Affectation;
import com.backend.wacdo.repository.AffectationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AffectationService {

    @Autowired
    private AffectationRepository repository;

    public List<AffectationDTO> getAllAffectationsDTO() {
        return repository.findAllAffectationsDTO();
    }

    public Optional<Affectation> getById(Long id) {
        return repository.findById(id);
    }

    public Affectation create(Affectation affectation) {
        return repository.save(affectation);
    }

    public Affectation update(Long id, Affectation affectation) {
        affectation.setId(id);
        return repository.save(affectation);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
