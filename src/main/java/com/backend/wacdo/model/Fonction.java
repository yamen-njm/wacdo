package com.backend.wacdo.model;
// `Fonction.java`
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Entity
@Table(name = "fonctions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "affectations")
public class Fonction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer id;
    private String intitule;
    private String description;

    @OneToMany(mappedBy = "fonction")
    @JsonIgnore
    private List<Affectation> affectations = new ArrayList<>();
}