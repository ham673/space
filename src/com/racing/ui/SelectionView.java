/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;

/**
 *
 * @author User
 */




import com.racing.model.Vehicle;
import com.racing.model.VehicleType;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.function.Consumer;

public class SelectionView extends VBox {

    public SelectionView(Consumer<RaceConfig> onStart) {
        setAlignment(Pos.CENTER);
        setSpacing(22);
        setPadding(new Insets(24));
        setStyle("-fx-background-color: linear-gradient(to bottom, #0d1117, #161b22);");

        Label title = new Label("NEON NIGHT RACING");
        title.setStyle("-fx-font-size: 46px; -fx-font-weight: bold; -fx-text-fill: #e6edf3;"
                + "-fx-effect: dropshadow(gaussian, #05d9e8, 16, 0.5, 0, 0);");

        PlayerPanel player1 = new PlayerPanel("Player 1", "W / A / S / D", TrackRenderer.PLAYER_COLORS[0],
                VehicleType.SPORTS_CAR);
        PlayerPanel player2 = new PlayerPanel("Player 2", "Arrow keys", TrackRenderer.PLAYER_COLORS[1],
                VehicleType.TRUCK);
        HBox panels = new HBox(40, player1, player2);
        panels.setAlignment(Pos.CENTER);

        ComboBox<Integer> laps = new ComboBox<>(FXCollections.observableArrayList(1, 3, 5));
        laps.setValue(3);
        laps.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        Label lapsLabel = new Label("Number of laps:");
        lapsLabel.setStyle("-fx-text-fill: #e6edf3; -fx-font-size: 16px; -fx-font-weight: bold;");
        HBox lapsBox = new HBox(12, lapsLabel, laps);
        lapsBox.setAlignment(Pos.CENTER);

        Button start = new Button("START RACE");
        start.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-background-color: #00f5d4;"
                + "-fx-text-fill: #0d1117; -fx-padding: 12 44; -fx-background-radius: 8;"
                + "-fx-effect: dropshadow(gaussian, #00f5d4, 12, 0.4, 0, 0);");
        start.setOnAction(e -> onStart.accept(
                new RaceConfig(player1.getSelected(), player2.getSelected(), laps.getValue())));

        getChildren().addAll(title, panels, lapsBox, start);
    }

    private static class PlayerPanel extends VBox {
        private static final double MAX_SPEED = maxOf(0);
        private static final double MAX_ACCELERATION = maxOf(1);
        private static final double MAX_HANDLING = maxOf(2);

        private final String colorHex;
        private final Canvas previewCanvas = new Canvas(240, 95);
        private final ComboBox<VehicleType> chooser;
        private final ProgressBar speedBar = new ProgressBar();
        private final ProgressBar accelerationBar = new ProgressBar();
        private final ProgressBar handlingBar = new ProgressBar();
        private final Label special = new Label();

        PlayerPanel(String name, String controls, String colorHex, VehicleType initial) {
            this.colorHex = colorHex;
            setSpacing(12);
            setPadding(new Insets(18));
            setPrefWidth(340);
            setStyle("-fx-background-color: rgba(255,255,255,0.04); -fx-background-radius: 12;"
                    + "-fx-border-color: " + colorHex + "; -fx-border-width: 3; -fx-border-radius: 12;");

            Label heading = new Label(name);
            heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: " + colorHex + ";");
            Label controlsLabel = new Label("Controls: " + controls);
            controlsLabel.setStyle("-fx-text-fill: #8b949e;");

            StackPane previewBox = new StackPane(previewCanvas);
            previewBox.setStyle("-fx-background-color: #161b22; -fx-background-radius: 8;"
                    + "-fx-border-color: #30363d; -fx-border-width: 1.5; -fx-border-radius: 8;");

            chooser = new ComboBox<>(FXCollections.observableArrayList(VehicleType.values()));
            chooser.setMaxWidth(Double.MAX_VALUE);
            chooser.setValue(initial);
            chooser.valueProperty().addListener((obs, oldValue, newValue) -> refresh());

            speedBar.setStyle("-fx-accent: " + colorHex + ";");
            accelerationBar.setStyle("-fx-accent: " + colorHex + ";");
            handlingBar.setStyle("-fx-accent: " + colorHex + ";");

            GridPane stats = new GridPane();
            stats.setHgap(10);
            stats.setVgap(8);
            addStatRow(stats, 0, "Top speed", speedBar);
            addStatRow(stats, 1, "Acceleration", accelerationBar);
            addStatRow(stats, 2, "Handling", handlingBar);

            special.setWrapText(true);
            special.setStyle("-fx-text-fill: #00f5d4; -fx-font-style: italic;");

            getChildren().addAll(heading, controlsLabel, previewBox, chooser, stats, special);
            refresh();
        }

        VehicleType getSelected() {
            return chooser.getValue();
        }

        private void refresh() {
            Vehicle v = chooser.getValue().create();
            speedBar.setProgress(v.getMaxSpeed() / MAX_SPEED);
            accelerationBar.setProgress(v.getAcceleration() / MAX_ACCELERATION);
            handlingBar.setProgress(v.getHandling() / MAX_HANDLING);
            special.setText("Special: " + v.getSpecialEffect());

            GraphicsContext g = previewCanvas.getGraphicsContext2D();
            g.clearRect(0, 0, previewCanvas.getWidth(), previewCanvas.getHeight());
            TrackRenderer.drawVehiclePreview(g, v, Color.web(colorHex),
                    previewCanvas.getWidth() / 2, previewCanvas.getHeight() / 2, 2.2);
        }

        private static void addStatRow(GridPane grid, int row, String text, ProgressBar bar) {
            Label label = new Label(text);
            label.setStyle("-fx-text-fill: #e6edf3;");
            label.setPrefWidth(100);
            bar.setPrefWidth(190);
            grid.add(label, 0, row);
            grid.add(bar, 1, row);
        }

        private static double maxOf(int stat) {
            double max = 0;
            for (VehicleType type : VehicleType.values()) {
                Vehicle v = type.create();
                double value = stat == 0 ? v.getMaxSpeed() : stat == 1 ? v.getAcceleration() : v.getHandling();
                max = Math.max(max, value);
            }
            return max;
        }
    }
}