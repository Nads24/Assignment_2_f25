package Main;

import java.util.ArrayList;
import java.util.List;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MarathonRaceController {

    private final List<Runner> runners = new ArrayList<>();
    private final List<ImageView> runnerViews = new ArrayList<>();
    private final List<TranslateTransition> transitions = new ArrayList<>();

    private boolean raceStarted = false;
    private String winner = "";

    @FXML private Button exitButton;
    @FXML private GridPane finishPane;
    @FXML private Button pauseButton;
    @FXML private Label resultLabel;
    @FXML private Pane runnerPane;
    @FXML private Button startButton;

    @FXML
    public void initialize() {

        createFinishLinePattern();

        String[] names = {
                "Swift Sam", "Rapid Rachel", "Turbo Tom",
                "Lightning Lucy", "Blaze Ben"
        };

        String[] numbers = { "1", "2", "3", "4", "5" };
        String[] colors = { "Crimson", "Emerald", "Sapphire", "Violet", "Gold" };

        // **ONE IMAGE USED FOR ALL RUNNERS**
        Image runImage = new Image("/media/run.gif");

        double startX = 0;

        for (int i = 0; i < 5; i++) {

            Runner runner = new Runner(
                    names[i],
                    numbers[i],
                    colors[i],
                    startX,
                    "/media/run.gif" // same image
            );

            runners.add(runner);

            // create view
            ImageView view = new ImageView(runImage);
            view.setFitWidth(60);
            view.setFitHeight(60);
            view.setLayoutY(i * 70);
            view.setLayoutX(startX);

            runnerViews.add(view);
            runnerPane.getChildren().add(view);

            // calculate race duration
            double distance = 500;
            double time = distance / runner.getSpeed();

            TranslateTransition tt = new TranslateTransition(Duration.seconds(time), view);
            tt.setByX(distance);

            final Runner r = runner;

            tt.setOnFinished(e -> {
                if (winner.isEmpty()) {
                    winner = r.getName();
                    resultLabel.setText(
                            "Winner: " + r.getName() +
                            " (Number: " + r.getNumber() +
                            ", Color: " + r.getColor() + ")"
                    );
                }
            });

            transitions.add(tt);
        }

        startButton.setOnAction(e -> startRace());
        pauseButton.setOnAction(e -> pauseRace());
        exitButton.setOnAction(e -> exitApp());

        resultLabel.setText("Welcome to the Marathon Race!\nPress Start to begin.");
    }

    private void createFinishLinePattern() {
        for (int i = 0; i < finishPane.getRowCount(); i++) {
            for (int j = 0; j < finishPane.getColumnCount(); j++) {
                if ((i + j) % 2 == 0) {
                    Pane pane = new Pane();
                    pane.setStyle("-fx-background-color: black");
                    finishPane.add(pane, j, i);
                }
            }
        }
    }

    private void startRace() {
        startButton.setDisable(true);

        if (!raceStarted) {
            raceStarted = true;
            for (TranslateTransition tt : transitions) tt.play();
            resultLabel.setText("Race started! Good luck runners!");
        } else {
            for (TranslateTransition tt : transitions) tt.play();
        }
    }

    private void pauseRace() {
        for (TranslateTransition tt : transitions) tt.pause();
        startButton.setDisable(false);
        resultLabel.setText("Race paused.");
    }

    private void exitApp() {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }
}
