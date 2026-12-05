/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public class Boost extends TrackObject {
    private static final double DURATION_SECONDS = 2.0;

    public Boost(double centerX, double centerY) {
        super(centerX, centerY, 64, 32);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.applyBoost(DURATION_SECONDS);
    }

    @Override
    public TrackObjectType getType() {
        return TrackObjectType.BOOST;
    }
}
