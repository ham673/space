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

public class Track {
    public static final double WIDTH = 1200;
    public static final double HEIGHT = 800;

    public static final class StartPosition {
        private final double x;
        private final double y;
        private final double heading;

        public StartPosition(double x, double y, double heading) {
            this.x = x;
            this.y = y;
            this.heading = heading;
        }

        public double getX() { return x; }
        public double getY() { return y; }
        public double getHeading() { return heading; }
    }

    private final Rect outerRoad;
    private final Rect island;
    private final Rect finishLine;
    private final List<Rect> checkpoints;
    private final List<TrackObject> objects;
    private final List<StartPosition> startPositions;

    public Track(Rect outerRoad, Rect island, Rect finishLine, List<Rect> checkpoints,
                 List<TrackObject> objects, List<StartPosition> startPositions) {
        if (checkpoints.size() < 4 || checkpoints.size() > 6) {
            throw new IllegalArgumentException("A track needs 4 to 6 checkpoints");
        }
        this.outerRoad = outerRoad;
        this.island = island;
        this.finishLine = finishLine;
        this.checkpoints = new ArrayList<>(checkpoints);
        this.objects = new ArrayList<>(objects);
        this.startPositions = new ArrayList<>(startPositions);
    }

    public static Track createDefault() {
        Rect outer = new Rect(10, 10, 1180, 780);
        Rect island = new Rect(370, 290, 460, 220);
        Rect finish = new Rect(580, 510, 20, 280);

        List<Rect> checkpoints = new ArrayList<>();
        checkpoints.add(new Rect(830, 390, 360, 20));
        checkpoints.add(new Rect(760, 10, 20, 280));
        checkpoints.add(new Rect(420, 10, 20, 280));
        checkpoints.add(new Rect(10, 390, 360, 20));
        checkpoints.add(new Rect(380, 510, 20, 280));

        List<TrackObject> objects = new ArrayList<>();
        objects.add(new Obstacle(850, 580));
        objects.add(new Obstacle(1030, 720));
        objects.add(new Obstacle(1110, 500));
        objects.add(new Obstacle(920, 270));
        objects.add(new Obstacle(900, 110));
        objects.add(new Obstacle(600, 190));
        objects.add(new Obstacle(300, 90));
        objects.add(new Obstacle(100, 230));
        objects.add(new Obstacle(260, 480));
        objects.add(new Obstacle(250, 710));
        objects.add(new Obstacle(460, 570));

        objects.add(new Boost(710, 650));
        objects.add(new Boost(1120, 360));
        objects.add(new Boost(520, 80));
        objects.add(new Boost(80, 360));

        objects.add(new OilSpill(1080, 660));
        objects.add(new OilSpill(1090, 110));
        objects.add(new OilSpill(120, 110));
        objects.add(new OilSpill(120, 660));
        objects.add(new OilSpill(680, 80));

        List<StartPosition> grid = new ArrayList<>();
        grid.add(new StartPosition(500, 585, 0));
        grid.add(new StartPosition(500, 705, 0));

        return new Track(outer, island, finish, checkpoints, objects, grid);
    }

    public List<Rect> getBarriers() {
        List<Rect> barriers = new ArrayList<>();
        barriers.add(island);
        barriers.add(new Rect(700, 10, 50, 135));
        barriers.add(new Rect(450, 155, 50, 135));
        barriers.add(new Rect(1030, 290, 160, 45));
        barriers.add(new Rect(830, 450, 160, 45));
        barriers.add(new Rect(10, 450, 160, 45));
        barriers.add(new Rect(210, 290, 160, 45));
        barriers.add(new Rect(730, 665, 50, 125));
        return barriers;
    }

    public boolean isOnRoad(double x, double y) {
        if (!outerRoad.contains(x, y)) {
            return false;
        }
        for (Rect b : getBarriers()) {
            if (b.contains(x, y)) {
                return false;
            }
        }
        return true;
    }

    public Rect getOuterRoad() { return outerRoad; }
    public Rect getIsland() { return island; }
    public Rect getFinishLine() { return finishLine; }
    public int getCheckpointCount() { return checkpoints.size(); }
    public Rect getCheckpoint(int index) { return checkpoints.get(index); }
    public List<Rect> getCheckpoints() { return Collections.unmodifiableList(checkpoints); }
    public List<TrackObject> getObjects() { return Collections.unmodifiableList(objects); }
    public StartPosition getStartPosition(int slot) { return startPositions.get(slot); }
    public int getStartSlots() { return startPositions.size(); }
}