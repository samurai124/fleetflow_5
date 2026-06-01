package org.example.fleetflow.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.example.fleetflow.Enums.UserRole;

import java.util.List;


@AllArgsConstructor
@Setter
@Getter
@Entity
public class Client extends User{


    public Client(){
        super();
        this.setRole(UserRole.ROLE_CLIENT);
    }


    @OneToMany(mappedBy = "client")
    @JsonIgnore
    List<Livraison> livraisons;

}
