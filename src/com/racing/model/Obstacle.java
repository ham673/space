/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public class Obstacle extends TrackObject {
    private static final double DEFAULT_IMPACT = 0.45;

    private final double impact;

    public Obstacle(double centerX, double centerY) {
        this(centerX, centerY, DEFAULT_IMPACT);
    }

    public Obstacle(double centerX, double centerY, double impact) {
        super(centerX, centerY, 26, 26);
        this.impact = impact;
    }

    /** Base fraction (0..1) of speed an average vehicle loses when hitting this obstacle. */
    public double getImpact() {
        return impact;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.onCollision(this);
        deactivate();
    }

    @Override
    public TrackObjectType getType() {
        return TrackObjectType.OBSTACLE;
    }
}
