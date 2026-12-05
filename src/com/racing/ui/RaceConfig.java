/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;

/**
 *
 * @author User
 */


import com.racing.model.VehicleType;

public class RaceConfig {
    private final VehicleType player1;
    private final VehicleType player2;
    private final int laps;

    public RaceConfig(VehicleType player1, VehicleType player2, int laps) {
        this.player1 = player1;
        this.player2 = player2;
        this.laps = laps;
    }

    public VehicleType getPlayer1() { return player1; }
    public VehicleType getPlayer2() { return player2; }
    public int getLaps() { return laps; }
}
