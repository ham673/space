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
        Rect finish = new Rect(590, 510, 20, 280);

        List<Rect> checkpoints = new ArrayList<>();
        checkpoints.add(new Rect(830, 390, 360, 20));
        checkpoints.add(new Rect(760, 10, 20, 280));
        checkpoints.add(new Rect(420, 10, 20, 280));
        checkpoints.add(new Rect(10, 390, 360, 20));
        checkpoints.add(new Rect(390, 510, 20, 280));

        List<TrackObject> objects = new ArrayList<>();
        objects.add(new Obstacle(850, 580));
        objects.add(new Obstacle(980, 720));
        objects.add(new Obstacle(1110, 520));
        objects.add(new Obstacle(910, 280));
        objects.add(new Obstacle(850, 90));
        objects.add(new Obstacle(600, 210));
        objects.add(new Obstacle(350, 90));
        objects.add(new Obstacle(90, 280));
        objects.add(new Obstacle(290, 520));
        objects.add(new Obstacle(220, 720));
        objects.add(new Obstacle(350, 580));

        objects.add(new Boost(750, 650));
        objects.add(new Boost(1110, 400));
        objects.add(new Boost(600, 80));
        objects.add(new Boost(90, 400));

        objects.add(new OilSpill(1080, 660));
        objects.add(new OilSpill(1080, 140));
        objects.add(new OilSpill(120, 140));
        objects.add(new OilSpill(120, 660));

        List<StartPosition> grid = new ArrayList<>();
        grid.add(new StartPosition(500, 585, 0));
        grid.add(new StartPosition(500, 715, 0));

        return new Track(outer, island, finish, checkpoints, objects, grid);
    }

    public List<Rect> getBarriers() {
        List<Rect> barriers = new ArrayList<>();
        barriers.add(island);

        barriers.add(new Rect(710, 10, 45, 130));
        barriers.add(new Rect(445, 160, 45, 130));

        barriers.add(new Rect(1030, 300, 160, 45));
        barriers.add(new Rect(830, 455, 160, 45));

        barriers.add(new Rect(10, 455, 160, 45));
        barriers.add(new Rect(210, 300, 160, 45));

        barriers.add(new Rect(840, 660, 45, 130));
        barriers.add(new Rect(315, 660, 45, 130));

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