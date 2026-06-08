package org.example.fleetflow.model;

import jakarta.persistence.Entity;
import org.example.fleetflow.Enums.UserRole;

@Entity
public class Admin extends User{
    public Admin(){
        super();
        this.setRole(UserRole.ROLE_ADMIN);
    }
}
