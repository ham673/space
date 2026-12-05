/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */

    public class Bike extends Vehicle {
    private static final double IMPACT_FACTOR = 1.6;

    public Bike() {
        super("Bike", 360, 220, 3.0, 36, 14);
    }

    @Override
    public void onCollision(Obstacle obstacle) {
        reduceSpeedByFraction(obstacle.getImpact() * IMPACT_FACTOR);
    }

    @Override
    public String getSpecialEffect() {
        return "Hitting an obstacle costs more speed";
    }
}


