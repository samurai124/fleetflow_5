package org.example.fleetflow.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.fleetflow.Enums.Statutvehicule;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Matricule est obligatoire")
    private String matricule;

    @NotBlank(message = "Type du vehicule est obligatoire")
    private String type;

    @NotNull(message = "Capacite est obligatoire")
    private Double capacite;

    @Enumerated(EnumType.STRING)
    private Statutvehicule statut;

    @OneToMany(mappedBy = "vehicule")
    @JsonIgnore
    List<Livraison> livraisons;

}
