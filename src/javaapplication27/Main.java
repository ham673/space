/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication27;

/**
 *
 * @author User
 */
import com.racing.model.Track;
import com.racing.ui.RaceConfig;
import com.racing.ui.RaceView;
import com.racing.ui.SelectionView;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Main extends Application {
    private Scene scene;
    private RaceView currentRace;

    @Override
    public void start(Stage stage) {
        Rectangle2D screen = Screen.getPrimary().getVisualBounds();
        double width = Math.min(Track.WIDTH, screen.getWidth());
        double height = Math.min(Track.HEIGHT + 110, screen.getHeight() - 40);

        scene = new Scene(new Pane(), width, height);
        stage.setTitle("Top-Down Racing");
        stage.setScene(scene);
        showMenu();
        stage.show();
    }

    private void showMenu() {
        stopRace();
        scene.setRoot(new SelectionView(this::startRace));
    }

    private void startRace(RaceConfig config) {
        stopRace();
        currentRace = new RaceView(scene, config,
                () -> startRace(config),
                this::showMenu);
        scene.setRoot(currentRace);
        currentRace.start();
    }

    private void stopRace() {
        if (currentRace != null) {
            currentRace.stop();
            currentRace = null;
        }
    }
}
