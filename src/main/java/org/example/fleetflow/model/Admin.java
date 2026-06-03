package org.example.fleetflow.model;

import org.example.fleetflow.Enums.UserRole;

public class Admin extends User{
    public Admin(){
        super();
        this.setRole(UserRole.ROLE_ADMIN);
    }
}
