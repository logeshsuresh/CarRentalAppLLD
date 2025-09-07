package org.logesh.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class User {

    private String username;
    private String email;
    private String driverLicense;
    private double points;

    public User(String username, String email, String driverLicense) {
        this.username = username;
        this.email = email;
        this.driverLicense = driverLicense;
        this.points = 0;
    }

    public void updatePoints(double delta) {
        this.points += delta;
    }

}
