/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
 

public class Truck extends Vehicle {
    private static final double IMPACT_FACTOR = 0.3;

    public Truck() {
        super("Truck", 300, 150, 1.7, 48, 28);
    }

    @Override
    public void onCollision(Obstacle obstacle) {
        reduceSpeedByFraction(obstacle.getImpact() * IMPACT_FACTOR);
    }

    @Override
    public String getSpecialEffect() {
        return "Obstacles slow it down much less";
    }
}