/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;

/**
 *
 * @author User
 */











import com.racing.model.Bike;
import com.racing.model.Player;
import com.racing.model.Race;
import com.racing.model.Rect;
import com.racing.model.Track;
import com.racing.model.TrackObject;
import com.racing.model.Truck;
import com.racing.model.Vehicle;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.util.List;

public class TrackRenderer {
    public static final String[] PLAYER_COLORS = {"#ff2a6d", "#05d9e8"};

    private static final Color BG_OUTER = Color.web("#0d1117");
    private static final Color BG_ISLAND = Color.web("#161b22");
    private static final Color ROAD = Color.web("#21262d");

    private final GraphicsContext gc;
    private boolean debug;

    public TrackRenderer(GraphicsContext gc) {
        this.gc = gc;
    }

    public void toggleDebug() {
        debug = !debug;
    }

    public void render(Race race) {
        Track track = race.getTrack();
        drawTrack(track);
        if (debug) {
            drawCheckpoints(track);
        }
        for (TrackObject object : track.getObjects()) {
            if (object.isActive()) {
                drawObject(object);
            }
        }
        for (int i = 0; i < race.getPlayers().size(); i++) {
            drawVehicle(race.getPlayers().get(i), Color.web(PLAYER_COLORS[i % PLAYER_COLORS.length]));
        }
    }

    public static void drawVehiclePreview(GraphicsContext g, Vehicle v, Color color, double cx, double cy, double scale) {
        g.save();
        g.translate(cx, cy);
        g.scale(scale, scale);
        double length = v.getLength();
        double width = v.getWidth();
        if (v instanceof Truck) {
            drawTruck(g, length, width, color);
        } else if (v instanceof Bike) {
            drawBike(g, length, width, color);
        } else {
            drawSportsCar(g, length, width, color);
        }
        g.restore();
    }

    private void drawTrack(Track track) {
        gc.setFill(BG_OUTER);
        gc.fillRect(0, 0, Track.WIDTH, Track.HEIGHT);

        Rect outer = track.getOuterRoad();
        gc.setFill(ROAD);
        gc.fillRoundRect(outer.getX(), outer.getY(), outer.getWidth(), outer.getHeight(), 45, 45);

        Rect island = track.getIsland();
        gc.setFill(BG_ISLAND);
        gc.fillRoundRect(island.getX(), island.getY(), island.getWidth(), island.getHeight(), 55, 55);

        drawIslandDetails(island);
        drawRoadArrows(outer, island);

        drawKerb(outer, Color.web("#05d9e8"), 45);
        drawKerb(island, Color.web("#ff2a6d"), 55);

        drawTurnBarriers(track.getBarriers(), island);

        drawFinishLine(track.getFinishLine());

        gc.setStroke(Color.web("#30363d"));
        gc.setLineWidth(6);
        gc.strokeRect(0, 0, Track.WIDTH, Track.HEIGHT);
    }

    private void drawTurnBarriers(List<Rect> barriers, Rect island) {
        for (Rect b : barriers) {
            if (b == island) {
                continue;
            }
            gc.setFill(Color.web("#161b22"));
            gc.fillRoundRect(b.getX(), b.getY(), b.getWidth(), b.getHeight(), 16, 16);
            drawKerb(b, Color.web("#ffd60a"), 16);
        }
    }

    private void drawIslandDetails(Rect island) {
        gc.setStroke(Color.web("#ff2a6d", 0.3));
        gc.setLineWidth(2);
        gc.strokeRoundRect(island.getX() + 14, island.getY() + 14,
                island.getWidth() - 28, island.getHeight() - 28, 40, 40);

        gc.setFill(Color.web("#0d1117"));
        gc.fillRoundRect(island.getCenterX() - 155, island.getCenterY() - 45, 310, 90, 20, 20);
        gc.setStroke(Color.web("#ff2a6d", 0.7));
        gc.setLineWidth(2);
        gc.strokeRoundRect(island.getCenterX() - 155, island.getCenterY() - 45, 310, 90, 20, 20);

        gc.setFill(Color.web("#e6edf3", 0.85));
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("NEON ARENA", island.getCenterX(), island.getCenterY() - 4);

        gc.setFill(Color.web("#ff2a6d", 0.9));
        gc.setFont(Font.font("Monospaced", FontWeight.BOLD, 13));
        gc.fillText("RESTRICTED ZONE", island.getCenterX(), island.getCenterY() + 20);
    }

    private void drawRoadArrows(Rect outer, Rect island) {
        gc.setFill(Color.color(1, 1, 1, 0.14));
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 34));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(">>>", (outer.getCenterX() + 220), (island.getMaxY() + outer.getMaxY()) / 2 + 12);
        gc.fillText("<<<", (outer.getCenterX() - 60), (outer.getY() + island.getY()) / 2 + 12);
    }

    private void drawKerb(Rect r, Color accent, double arc) {
        gc.setLineWidth(5);
        gc.setStroke(accent);
        gc.setLineDashes(20, 20);
        gc.strokeRoundRect(r.getX(), r.getY(), r.getWidth(), r.getHeight(), arc, arc);
        gc.setStroke(Color.web("#e6edf3"));
        gc.setLineDashOffset(20);
        gc.strokeRoundRect(r.getX(), r.getY(), r.getWidth(), r.getHeight(), arc, arc);
        gc.setLineDashOffset(0);
        gc.setLineDashes((double[]) null);
    }

    private void drawFinishLine(Rect line) {
        double cell = 10;
        int cols = (int) Math.round(line.getWidth() / cell);
        int rows = (int) Math.round(line.getHeight() / cell);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                gc.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.web("#0d1117"));
                gc.fillRect(line.getX() + col * cell, line.getY() + row * cell, cell, cell);
            }
        }
    }

    private void drawCheckpoints(Track track) {
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        gc.setTextAlign(TextAlignment.CENTER);
        for (int i = 0; i < track.getCheckpointCount(); i++) {
            Rect cp = track.getCheckpoint(i);
            gc.setFill(Color.color(1, 0.9, 0, 0.30));
            gc.fillRect(cp.getX(), cp.getY(), cp.getWidth(), cp.getHeight());
            gc.setStroke(Color.YELLOW);
            gc.setLineWidth(2);
            gc.strokeRect(cp.getX(), cp.getY(), cp.getWidth(), cp.getHeight());
            gc.setFill(Color.WHITE);
            gc.fillText("CP" + (i + 1), cp.getCenterX(), cp.getCenterY() + 5);
        }
    }

    private void drawObject(TrackObject o) {
        double x = o.getX();
        double y = o.getY();
        double w = o.getWidth();
        double h = o.getHeight();
        switch (o.getType()) {
            case OBSTACLE:
                gc.setFill(Color.web("#ff5400"));
                gc.fillPolygon(
                        new double[]{x, x + w / 2, x, x - w / 2},
                        new double[]{y - h / 2, y, y + h / 2, y}, 4);
                gc.setStroke(Color.WHITE);
                gc.setLineWidth(2);
                gc.strokePolygon(
                        new double[]{x, x + w / 2, x, x - w / 2},
                        new double[]{y - h / 2, y, y + h / 2, y}, 4);
                break;
            case BOOST:
                gc.setFill(Color.web("#00f5d4"));
                gc.fillRoundRect(x - w / 2, y - h / 2, w, h, 8, 8);
                gc.setStroke(Color.WHITE);
                gc.setLineWidth(2);
                gc.strokeRoundRect(x - w / 2, y - h / 2, w, h, 8, 8);
                gc.setFill(Color.web("#0d1117"));
                gc.setFont(Font.font("Arial", FontWeight.BOLD, 20));
                gc.setTextAlign(TextAlignment.CENTER);
                gc.fillText(">>>", x, y + 7);
                break;
            case OIL_SPILL:
                gc.setFill(Color.color(0.02, 0.02, 0.04, 0.95));
                gc.fillOval(x - w / 2, y - h / 2, w, h);
                gc.setStroke(Color.web("#9b5de5", 0.6));
                gc.setLineWidth(2);
                gc.strokeOval(x - w / 2 + 3, y - h / 2 + 3, w - 6, h - 6);
                break;
            default:
                break;
        }
    }

    private void drawVehicle(Player player, Color color) {
        Vehicle v = player.getVehicle();
        double length = v.getLength();
        double width = v.getWidth();

        gc.save();
        gc.translate(v.getX(), v.getY());
        gc.rotate(Math.toDegrees(v.getHeading()));

        if (v.isOutOfControl()) {
            gc.setFill(Color.color(0.8, 0.8, 0.85, 0.35));
            gc.fillOval(-length / 2 - 14, -width / 2 - 4, 14, 14);
            gc.fillOval(-length / 2 - 22, width / 2 - 10, 12, 12);
        }

        if (v.isBoosted()) {
            gc.setFill(Color.web("#00f5d4"));
            gc.fillPolygon(
                    new double[]{-length / 2, -length / 2 - 22, -length / 2},
                    new double[]{-width / 3, 0, width / 3}, 3);
            gc.setFill(Color.WHITE);
            gc.fillPolygon(
                    new double[]{-length / 2, -length / 2 - 12, -length / 2},
                    new double[]{-width / 5, 0, width / 5}, 3);
        }

        if (v instanceof Truck) {
            drawTruck(gc, length, width, color);
        } else if (v instanceof Bike) {
            drawBike(gc, length, width, color);
        } else {
            drawSportsCar(gc, length, width, color);
        }

        if (v.isOutOfControl()) {
            gc.setStroke(Color.YELLOW);
            gc.setLineWidth(2);
            gc.setLineDashes(6, 4);
            gc.strokeOval(-length / 2 - 6, -length / 2 - 6, length + 12, length + 12);
            gc.setLineDashes((double[]) null);
        }
        gc.restore();

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(player.getName().replace("Player ", "P"), v.getX(), v.getY() - length / 2 - 8);
    }

    private static void drawSportsCar(GraphicsContext g, double length, double width, Color color) {
        g.setFill(Color.BLACK);
        g.fillRect(-length * 0.35, -width / 2 - 2, length * 0.22, 3);
        g.fillRect(-length * 0.35, width / 2 - 1, length * 0.22, 3);
        g.fillRect(length * 0.18, -width / 2 - 2, length * 0.22, 3);
        g.fillRect(length * 0.18, width / 2 - 1, length * 0.22, 3);

        g.setFill(color);
        g.fillRoundRect(-length / 2, -width / 2, length, width, 12, 12);
        g.setStroke(Color.WHITE);
        g.setLineWidth(1.5);
        g.strokeRoundRect(-length / 2, -width / 2, length, width, 12, 12);

        g.setFill(Color.color(1, 1, 1, 0.85));
        g.fillRect(-length / 2 + 4, -3, length - 8, 2);
        g.fillRect(-length / 2 + 4, 1, length - 8, 2);

        g.setFill(Color.web("#0d1117"));
        g.fillRoundRect(-length * 0.05, -width / 2 + 3, length * 0.28, width - 6, 6, 6);

        g.setFill(color.darker());
        g.fillRect(-length / 2 - 2, -width / 2 + 1, 5, width - 2);

        g.setFill(Color.web("#fff3b0"));
        g.fillRect(length / 2 - 4, -width / 2 + 2, 4, 5);
        g.fillRect(length / 2 - 4, width / 2 - 7, 4, 5);
    }

    private static void drawTruck(GraphicsContext g, double length, double width, Color color) {
        g.setFill(Color.BLACK);
        g.fillRect(-length * 0.38, -width / 2 - 3, length * 0.25, 4);
        g.fillRect(-length * 0.38, width / 2 - 1, length * 0.25, 4);
        g.fillRect(length * 0.15, -width / 2 - 3, length * 0.25, 4);
        g.fillRect(length * 0.15, width / 2 - 1, length * 0.25, 4);

        g.setFill(color.darker());
        g.fillRoundRect(-length / 2, -width / 2, length * 0.62, width, 4, 4);
        g.setStroke(Color.BLACK);
        g.setLineWidth(2);
        g.strokeRoundRect(-length / 2, -width / 2, length * 0.62, width, 4, 4);

        g.setFill(color);
        g.fillRoundRect(length * 0.12, -width / 2 + 1, length * 0.38, width - 2, 6, 6);
        g.strokeRoundRect(length * 0.12, -width / 2 + 1, length * 0.38, width - 2, 6, 6);

        g.setFill(Color.web("#0d1117"));
        g.fillRect(length * 0.28, -width / 2 + 4, length * 0.16, width - 8);

        g.setFill(Color.web("#fff3b0"));
        g.fillRect(length / 2 - 3, -width / 2 + 3, 3, 6);
        g.fillRect(length / 2 - 3, width / 2 - 9, 3, 6);
    }

    private static void drawBike(GraphicsContext g, double length, double width, Color color) {
        g.setFill(Color.BLACK);
        g.fillRoundRect(-length / 2, -3, length * 0.3, 6, 3, 3);
        g.fillRoundRect(length / 2 - length * 0.3, -3, length * 0.3, 6, 3, 3);

        g.setFill(color);
        g.fillRoundRect(-length * 0.35, -width / 2, length * 0.7, width, 8, 8);
        g.setStroke(Color.WHITE);
        g.setLineWidth(1.5);
        g.strokeRoundRect(-length * 0.35, -width / 2, length * 0.7, width, 8, 8);

        g.setStroke(Color.LIGHTGRAY);
        g.setLineWidth(2.5);
        g.strokeLine(length * 0.15, -width / 2 - 4, length * 0.15, width / 2 + 4);

        g.setFill(Color.web("#0d1117"));
        g.fillOval(-length * 0.15, -width * 0.35, length * 0.25, width * 0.7);

        g.setFill(Color.web("#fff3b0"));
        g.fillOval(length * 0.32, -2.5, 4, 5);
    }
}