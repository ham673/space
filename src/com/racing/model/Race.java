/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author User
 */







import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race {
    public enum State { COUNTDOWN, RACING, FINISHED }

    public static final double COUNTDOWN_SECONDS = 3.0;
    private static final double GO_DISPLAY_SECONDS = 0.8;

    private final Track track;
    private final List<Player> players;
    private final int totalLaps;

    private State state = State.COUNTDOWN;
    private double countdownRemaining = COUNTDOWN_SECONDS;
    private double raceTime = 0;
    private Player winner;

    public Race(Track track, List<Player> players, int totalLaps) {
        if (totalLaps < 1) {
            throw new IllegalArgumentException("At least one lap is required");
        }
        if (players.size() > track.getStartSlots()) {
            throw new IllegalArgumentException("Not enough start positions for all players");
        }
        this.track = track;
        this.players = new ArrayList<>(players);
        this.totalLaps = totalLaps;
        for (int i = 0; i < this.players.size(); i++) {
            Track.StartPosition p = track.getStartPosition(i);
            this.players.get(i).getVehicle().resetTo(p.getX(), p.getY(), p.getHeading());
        }
    }

    public void update(double dt) {
        switch (state) {
            case COUNTDOWN:
                countdownRemaining -= dt;
                if (countdownRemaining <= 0) {
                    state = State.RACING;
                    raceTime = 0;
                }
                break;
            case RACING:
                raceTime += dt;
                for (Player player : players) {
                    updatePlayer(player, dt);
                }
                break;
            case FINISHED:
            default:
                break;
        }
    }

    private void updatePlayer(Player player, double dt) {
        Vehicle v = player.getVehicle();

        v.update(dt, player.getInput(), false);

        Rect outer = track.getOuterRoad();
        double half = (v.getLength() + v.getWidth()) / 4.0;
        boolean hitWall = v.clampPosition(
                outer.getX() + half,
                outer.getY() + half,
                outer.getMaxX() - half,
                outer.getMaxY() - half);

        for (Rect barrier : track.getBarriers()) {
            if (v.pushOutOf(barrier)) {
                hitWall = true;
            }
        }

        if (hitWall) {
            v.onWallHit();
        }

        for (TrackObject object : track.getObjects()) {
            if (object.isActive() && object.getBounds().intersects(v.getBounds())) {
                object.applyEffect(v);
            }
        }

        updateProgress(player);
    }

    private void updateProgress(Player player) {
        Vehicle v = player.getVehicle();
        Rect bounds = v.getBounds();

        int next = v.getCheckpointIndex();
        if (next < track.getCheckpointCount() && bounds.intersects(track.getCheckpoint(next))) {
            v.passCheckpoint();
        }

        if (v.getCheckpointIndex() == track.getCheckpointCount()
                && bounds.intersects(track.getFinishLine())) {
            v.completeLap();
            if (v.getLapsCompleted() >= totalLaps && !player.hasFinished()) {
                player.markFinished(raceTime);
                if (winner == null) {
                    winner = player;
                    state = State.FINISHED;
                }
            }
        }
    }

    public String getCountdownText() {
        if (state == State.COUNTDOWN) {
            return String.valueOf((int) Math.ceil(countdownRemaining));
        }
        if (state == State.RACING && raceTime < GO_DISPLAY_SECONDS) {
            return "GO!";
        }
        return "";
    }

    public static String formatTime(double seconds) {
        int totalCentis = (int) Math.round(seconds * 100);
        int minutes = totalCentis / 6000;
        int secs = (totalCentis / 100) % 60;
        int centis = totalCentis % 100;
        return String.format("%d:%02d.%02d", minutes, secs, centis);
    }

    public State getState() { return state; }
    public double getRaceTime() { return raceTime; }
    public int getTotalLaps() { return totalLaps; }
    public Player getWinner() { return winner; }
    public Track getTrack() { return track; }
    public List<Player> getPlayers() { return Collections.unmodifiableList(players); }
}