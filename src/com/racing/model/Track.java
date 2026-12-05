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
        Rect outer = new Rect(30, 30, 1140, 740);
        Rect island = new Rect(260, 210, 680, 340);
        Rect finish = new Rect(580, 550, 20, 220);

        List<Rect> checkpoints = new ArrayList<>();
        checkpoints.add(new Rect(940, 370, 230, 20));
        checkpoints.add(new Rect(760, 30, 20, 180));
        checkpoints.add(new Rect(420, 30, 20, 180));
        checkpoints.add(new Rect(30, 370, 230, 20));
        checkpoints.add(new Rect(380, 550, 20, 220));

        List<TrackObject> objects = new ArrayList<>();
        objects.add(new Obstacle(820, 620));
        objects.add(new Obstacle(920, 700));
        objects.add(new Obstacle(1040, 460));
        objects.add(new Obstacle(1070, 240));
        objects.add(new Obstacle(880, 100));
        objects.add(new Obstacle(600, 130));
        objects.add(new Obstacle(310, 90));
        objects.add(new Obstacle(120, 220));
        objects.add(new Obstacle(150, 480));
        objects.add(new Obstacle(270, 660));
        objects.add(new Obstacle(460, 610));

        objects.add(new Boost(720, 660));
        objects.add(new Boost(1055, 360));
        objects.add(new Boost(520, 115));
        objects.add(new Boost(145, 360));

        objects.add(new OilSpill(1010, 640));
        objects.add(new OilSpill(1020, 120));
        objects.add(new OilSpill(170, 120));
        objects.add(new OilSpill(170, 640));
        objects.add(new OilSpill(680, 115));

        List<StartPosition> grid = new ArrayList<>();
        grid.add(new StartPosition(500, 615, 0));
        grid.add(new StartPosition(500, 705, 0));

        return new Track(outer, island, finish, checkpoints, objects, grid);
    }

    public boolean isOnRoad(double x, double y) {
        return outerRoad.contains(x, y) && !island.contains(x, y);
    }

    public boolean isOnRoad(Rect bounds) {
        return bounds.getX() >= outerRoad.getX()
                && bounds.getMaxX() <= outerRoad.getMaxX()
                && bounds.getY() >= outerRoad.getY()
                && bounds.getMaxY() <= outerRoad.getMaxY()
                && !bounds.intersects(island);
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