package org.example.fleetflow.model;

import jakarta.persistence.Entity;
import org.example.fleetflow.Enums.UserRole;

@Entity
public class Manager extends User{
    public Manager(){
        super();
        this.setRole(UserRole.ROLE_MANAGER);
    }
}
