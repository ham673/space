/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public class DriveInput {
    private boolean accelerate;
    private boolean brake;
    private boolean left;
    private boolean right;

    public boolean isAccelerate() { return accelerate; }
    public boolean isBrake() { return brake; }
    public boolean isLeft() { return left; }
    public boolean isRight() { return right; }

    public void set(boolean accelerate, boolean brake, boolean left, boolean right) {
        this.accelerate = accelerate;
        this.brake = brake;
        this.left = left;
        this.right = right;
    }

    public void clear() {
        set(false, false, false, false);
    }
}
