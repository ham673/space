/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;

/**
 *
 * @author User
 */


import com.racing.model.Player;
import com.racing.model.Race;
import com.racing.model.Track;
import com.racing.model.Vehicle;
import javafx.animation.AnimationTimer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.beans.value.ChangeListener;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Window;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class RaceView extends BorderPane {
    private static final Set<KeyCode> GAME_KEYS = EnumSet.of(
            KeyCode.W, KeyCode.A, KeyCode.S, KeyCode.D,
            KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT);

    private final Scene scene;
    private final Race race;
    private final Canvas canvas = new Canvas(Track.WIDTH, Track.HEIGHT);
    private final TrackRenderer renderer = new TrackRenderer(canvas.getGraphicsContext2D());

    private final HudPanel hud1;
    private final HudPanel hud2;
    private final Label timerLabel = new Label("0:00.00");
    private final Label countdownLabel = new Label();
    private final VBox winnerPopup = new VBox(14);
    private final Label winnerName = new Label();
    private final Label winnerTime = new Label();

    private final Set<KeyCode> pressed = EnumSet.noneOf(KeyCode.class);
    private final EventHandler<KeyEvent> keyPressedFilter;
    private final EventHandler<KeyEvent> keyReleasedFilter;
    private final ChangeListener<Boolean> focusListener = (obs, wasFocused, isFocused) -> {
        if (!isFocused) {
            pressed.clear();
        }
    };
    private Window window;
    private AnimationTimer timer;

    public RaceView(Scene scene, RaceConfig config, Runnable onRestart, Runnable onMenu) {
        this.scene = scene;

        List<Player> players = Arrays.asList(
                new Player("Player 1", config.getPlayer1().create()),
                new Player("Player 2", config.getPlayer2().create()));
        race = new Race(Track.createDefault(), players, config.getLaps());

        hud1 = new HudPanel(TrackRenderer.PLAYER_COLORS[0], Pos.CENTER_LEFT);
        hud2 = new HudPanel(TrackRenderer.PLAYER_COLORS[1], Pos.CENTER_RIGHT);

        setStyle("-fx-background-color: #0d1117;");
        setTop(buildHudBar());
        setCenter(buildStage(onRestart, onMenu));

        keyPressedFilter = e -> {
            pressed.add(e.getCode());
            if (e.getCode() == KeyCode.F1) {
                renderer.toggleDebug();
            }
            if (GAME_KEYS.contains(e.getCode())) {
                e.consume();
            }
        };
        keyReleasedFilter = e -> {
            pressed.remove(e.getCode());
            if (GAME_KEYS.contains(e.getCode())) {
                e.consume();
            }
        };
    }

    private HBox buildHudBar() {
        timerLabel.setStyle("-fx-font-size: 34px; -fx-font-weight: bold; -fx-text-fill: #e6edf3;"
                + "-fx-font-family: 'Monospaced';");
        VBox timerBox = new VBox(timerLabel);
        timerBox.setAlignment(Pos.CENTER);

        Region left = new Region();
        Region right = new Region();
        HBox.setHgrow(left, Priority.ALWAYS);
        HBox.setHgrow(right, Priority.ALWAYS);

        HBox bar = new HBox(12, hud1, left, timerBox, right, hud2);
        bar.setAlignment(Pos.CENTER);
        bar.setPadding(new Insets(8, 14, 8, 14));
        bar.setStyle("-fx-background-color: #161b22; -fx-border-color: #30363d; -fx-border-width: 0 0 2 0;");
        return bar;
    }

    private StackPane buildStage(Runnable onRestart, Runnable onMenu) {
        StackPane stage = new StackPane();
        stage.setStyle("-fx-background-color: #0d1117;");
        stage.setMinSize(0, 0);

        NumberBinding scale = Bindings.min(
                stage.widthProperty().divide(Track.WIDTH),
                stage.heightProperty().divide(Track.HEIGHT));
        canvas.scaleXProperty().bind(scale);
        canvas.scaleYProperty().bind(scale);

        countdownLabel.setStyle("-fx-font-size: 150px; -fx-font-weight: bold; -fx-text-fill: #00f5d4;"
                + "-fx-effect: dropshadow(gaussian, #0d1117, 16, 0.8, 0, 0);");
        countdownLabel.setMouseTransparent(true);

        buildWinnerPopup(onRestart, onMenu);

        stage.getChildren().addAll(canvas, countdownLabel, winnerPopup);
        return stage;
    }

    private void buildWinnerPopup(Runnable onRestart, Runnable onMenu) {
        Label heading = new Label("WINNER!");
        heading.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-text-fill: #00f5d4;");
        winnerName.setStyle("-fx-font-size: 26px; -fx-text-fill: #e6edf3; -fx-font-weight: bold;");
        winnerTime.setStyle("-fx-font-size: 20px; -fx-text-fill: #8b949e;");

        Button restart = new Button("Restart");
        Button menu = new Button("Back to Menu");
        String buttonStyle = "-fx-font-size: 18px; -fx-font-weight: bold; -fx-padding: 8 24; -fx-background-radius: 8;";
        restart.setStyle(buttonStyle + "-fx-background-color: #00f5d4; -fx-text-fill: #0d1117;");
        menu.setStyle(buttonStyle + "-fx-background-color: #ff2a6d; -fx-text-fill: white;");
        restart.setOnAction(e -> onRestart.run());
        menu.setOnAction(e -> onMenu.run());

        HBox buttons = new HBox(16, restart, menu);
        buttons.setAlignment(Pos.CENTER);

        winnerPopup.getChildren().addAll(heading, winnerName, winnerTime, buttons);
        winnerPopup.setAlignment(Pos.CENTER);
        winnerPopup.setPadding(new Insets(28, 48, 28, 48));
        winnerPopup.setStyle("-fx-background-color: rgba(13,17,23,0.95); -fx-background-radius: 16;"
                + "-fx-border-color: #00f5d4; -fx-border-width: 3; -fx-border-radius: 16;");
        winnerPopup.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        winnerPopup.setVisible(false);
    }

    public void start() {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, keyPressedFilter);
        scene.addEventFilter(KeyEvent.KEY_RELEASED, keyReleasedFilter);
        window = scene.getWindow();
        if (window != null) {
            window.focusedProperty().addListener(focusListener);
        }

        timer = new AnimationTimer() {
            private long last = 0;

            @Override
            public void handle(long now) {
                if (last == 0) {
                    last = now;
                    return;
                }
                double dt = Math.min((now - last) / 1_000_000_000.0, 0.05);
                last = now;
                frame(dt);
            }
        };
        timer.start();
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
        scene.removeEventFilter(KeyEvent.KEY_PRESSED, keyPressedFilter);
        scene.removeEventFilter(KeyEvent.KEY_RELEASED, keyReleasedFilter);
        if (window != null) {
            window.focusedProperty().removeListener(focusListener);
        }
    }

    private void frame(double dt) {
        List<Player> players = race.getPlayers();
        players.get(0).getInput().set(
                pressed.contains(KeyCode.W), pressed.contains(KeyCode.S),
                pressed.contains(KeyCode.A), pressed.contains(KeyCode.D));
        players.get(1).getInput().set(
                pressed.contains(KeyCode.UP), pressed.contains(KeyCode.DOWN),
                pressed.contains(KeyCode.LEFT), pressed.contains(KeyCode.RIGHT));

        race.update(dt);
        renderer.render(race);
        updateHud();

        if (race.getState() == Race.State.FINISHED) {
            showWinner();
            timer.stop();
        }
    }

    private void updateHud() {
        hud1.update(race.getPlayers().get(0), race.getTotalLaps());
        hud2.update(race.getPlayers().get(1), race.getTotalLaps());
        timerLabel.setText(Race.formatTime(race.getRaceTime()));

        String text = race.getCountdownText();
        countdownLabel.setText(text);
        countdownLabel.setVisible(!text.isEmpty());
    }

    private void showWinner() {
        Player winner = race.getWinner();
        winnerName.setText(winner.getName() + "  (" + winner.getVehicle().getName() + ")");
        winnerTime.setText("Total time: " + Race.formatTime(winner.getFinishTime()));
        winnerPopup.setVisible(true);
    }

    private static class HudPanel extends VBox {
        private final Label title = new Label();
        private final Label lap = new Label();
        private final Label speed = new Label();
        private final Label status = new Label();
        private final ProgressBar speedBar = new ProgressBar(0);

        HudPanel(String colorHex, Pos alignment) {
            super(3);
            setAlignment(alignment);
            setPadding(new Insets(6, 12, 6, 12));
            setPrefWidth(300);
            setStyle("-fx-background-color: rgba(255,255,255,0.04); -fx-background-radius: 10;"
                    + "-fx-border-color: " + colorHex + "; -fx-border-width: 2; -fx-border-radius: 10;");

            title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: " + colorHex + ";");
            lap.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #e6edf3;");
            speed.setStyle("-fx-text-fill: #8b949e;");
            status.setStyle("-fx-font-weight: bold; -fx-text-fill: #00f5d4;");
            speedBar.setPrefWidth(180);
            speedBar.setStyle("-fx-accent: " + colorHex + ";");

            getChildren().addAll(title, lap, speedBar, speed, status);
        }

        void update(Player player, int totalLaps) {
            Vehicle v = player.getVehicle();
            int currentLap = Math.min(v.getLapsCompleted() + 1, totalLaps);
            title.setText(player.getName() + " - " + v.getName());
            lap.setText("Lap " + currentLap + "/" + totalLaps);
            double kmh = Math.abs(v.getSpeed()) * 0.5;
            speed.setText((int) kmh + " km/h" + (v.getSpeed() < -1 ? "  (reverse)" : ""));
            speedBar.setProgress(Math.min(1.0,
                    Math.abs(v.getSpeed()) / (v.getMaxSpeed() * Vehicle.BOOST_MULTIPLIER)));
            status.setText(v.isOutOfControl() ? "SLIDING!" : v.isBoosted() ? "BOOST!" : " ");
        }
    }
}