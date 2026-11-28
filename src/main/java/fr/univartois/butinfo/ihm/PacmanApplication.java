package fr.univartois.butinfo.ihm;

import fr.univartois.butinfo.ihm.controller.PacmanController;
import fr.univartois.butinfo.ihm.model.PacmanGame;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class PacmanApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("pacman-view.fxml"));
        javafx.scene.layout.BorderPane root = loader.load();

        Scene scene = new Scene(root);

        PacmanController controller = loader.getController();


        PacmanGame game = new PacmanGame();
        game.setController(controller);
        controller.setGame(game);

        controller.setScene(scene);

        game.startGame();

        primaryStage.setTitle("Pac-Man");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
