/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */
public class Player {
    private final String name;
    private final Vehicle vehicle;
    private final DriveInput input = new DriveInput();
    private double finishTime = -1;

    public Player(String name, Vehicle vehicle) {
        this.name = name;
        this.vehicle = vehicle;
    }

    public String getName() { return name; }
    public Vehicle getVehicle() { return vehicle; }
    public DriveInput getInput() { return input; }

    public boolean hasFinished() { return finishTime >= 0; }
    public double getFinishTime() { return finishTime; }

    void markFinished(double raceTime) {
        this.finishTime = raceTime;
    }
}
