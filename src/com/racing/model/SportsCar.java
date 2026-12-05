/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public class SportsCar extends Vehicle {
    private static final double CONTROL_LOSS_SECONDS = 0.8;

    public SportsCar() {
        super("Sports Car", 420, 300, 2.4, 40, 22);
    }

    @Override
    public void onCollision(Obstacle obstacle) {
        reduceSpeedByFraction(obstacle.getImpact());
        loseControl(CONTROL_LOSS_SECONDS);
    }

    @Override
    public String getSpecialEffect() {
        return "Loses control after hitting an obstacle";
    }
}
