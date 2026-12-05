/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public abstract class TrackObject {
    private final double x;
    private final double y;
    private final double width;
    private final double height;
    private boolean active = true;

    protected TrackObject(double centerX, double centerY, double width, double height) {
        this.x = centerX;
        this.y = centerY;
        this.width = width;
        this.height = height;
    }

    
    public abstract void applyEffect(Vehicle vehicle);

    public abstract TrackObjectType getType();

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }

   
    public boolean isActive() { return active; }

    protected void deactivate() { active = false; }

    public Rect getBounds() {
        return Rect.centered(x, y, width, height);
    }
}
