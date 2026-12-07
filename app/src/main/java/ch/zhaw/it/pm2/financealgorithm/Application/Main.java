package ch.zhaw.it.pm2.financealgorithm.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * This is the main class for a JavaFX application. It sets up the user interface and starts the application.
 */
public class Main extends Application {


    /**
     * Starts the application and initializes the user interface.
     * This method prepares the UI presenter, initializes it, and sets up the primary stage with a scene.
     *
     * @param primaryStage The primary stage for this application, onto which the scene is set and shown.
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/application.fxml")));
        Scene scene = new Scene(root, 640, 1200);
        primaryStage.setTitle("Wales Finance Algorithm");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * The main method to launch the application.
     * This is the entry point for the JavaFX application, which delegates to Application.launch.
     *
     * @param args The command-line arguments passed to the application.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
