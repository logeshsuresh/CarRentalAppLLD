package org.logesh.models;

import lombok.Data;

@Data
public class Location {

    private String address;
    private String city;
    private String state;
    private String zipcode;

    public Location(String address, String city, String state, String zipcode) {
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipcode = zipcode;
    }

}
