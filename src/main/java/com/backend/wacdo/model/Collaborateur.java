package com.backend.wacdo.model;
// `Collaborateur.java`

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Entity
@Table(name = "collaborateurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "affectations")
public class Collaborateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private LocalDate datePremiereEmbauche;
    private Boolean administrateur;
    private String motDePasse;

    @OneToMany(mappedBy = "collaborateur")
    @JsonIgnore
    private List<Affectation> affectations = new ArrayList<>();
}