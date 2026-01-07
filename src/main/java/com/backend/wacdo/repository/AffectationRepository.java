package com.backend.wacdo.repository;

import com.backend.wacdo.dto.AffectationDTO;
import com.backend.wacdo.model.Affectation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AffectationRepository extends JpaRepository<Affectation, Long> {
    @Query("SELECT new com.backend.wacdo.dto.AffectationDTO(" +
            "a.id, a.debut, a.fin) " +
            "FROM Affectation a")
    List<AffectationDTO> findAllAffectationsDTO();
//    @Override
//    @EntityGraph(attributePaths = {"collaborateur", "restaurant", "fonction"})
//    List<Affectation> findAll();
}
