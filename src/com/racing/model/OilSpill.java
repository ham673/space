/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public class OilSpill extends TrackObject {
    private static final double DURATION_SECONDS = 1.0;

    public OilSpill(double centerX, double centerY) {
        super(centerX, centerY, 56, 56);
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.loseControl(DURATION_SECONDS);
    }

    @Override
    public TrackObjectType getType() {
        return TrackObjectType.OIL_SPILL;
    }
}
