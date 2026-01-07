package com.backend.wacdo.model;
// `Restaurant.java`
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Entity
@Table(name = "restaurants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "affectations")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    private String nom;
    private String adresse;
    private String codePostal;
    private String ville;

    @OneToMany(mappedBy = "restaurant")
    @JsonIgnore
    private List<Affectation> affectations = new ArrayList<>();
}
