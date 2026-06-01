package org.example.fleetflow.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.fleetflow.Enums.UserRole;

import java.util.List;


@AllArgsConstructor
@Setter
@Getter
@Entity
public class Chauffeur extends User{

    @NotBlank(message = "Le permis type est obligatoire")
    protected String permisType;

    @NotNull(message = "Le champ disponible doit être défini")
    private boolean disponible;


    public Chauffeur(){
        super();
        this.setRole(UserRole.ROLE_CHAUFFEUR);
    }

    @OneToMany(mappedBy = "chauffeur")
    @JsonIgnore
    List<Livraison> livraisons;

}
