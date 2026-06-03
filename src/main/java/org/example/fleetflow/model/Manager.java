package org.example.fleetflow.model;

import org.example.fleetflow.Enums.UserRole;

public class Manager extends User{
    public Manager(){
        super();
        this.setRole(UserRole.ROLE_MANAGER);
    }
}
