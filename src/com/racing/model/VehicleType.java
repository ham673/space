/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public enum VehicleType {
    SPORTS_CAR("Sports Car"),
    TRUCK("Truck"),
    BIKE("Bike");

    private final String displayName;

    VehicleType(String displayName) {
        this.displayName = displayName;
    }

    
    public Vehicle create() {
        switch (this) {
            case SPORTS_CAR: return new SportsCar();
            case TRUCK: return new Truck();
            case BIKE: return new Bike();
            default: throw new IllegalStateException("Unknown vehicle type " + this);
        }
    }

    @Override
    public String toString() {
        return displayName;
    }
}