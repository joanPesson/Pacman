package fr.univartois.butinfo.ihm.controller;

import fr.univartois.butinfo.ihm.model.*;
import fr.univartois.butinfo.ihm.view.IPacmanController;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;


public class PacmanController implements IPacmanController {

    private ImageView playerView;

    private static final int TILE_SIZE = 32;


    @FXML private GridPane mapGrid;

    @FXML private Pane characterPane;

    @FXML private Label scoreLabel;

    @FXML private Label livesLabel;

    @FXML private Label gameOverLabel;

    @FXML private Label deadMessageLabel;

    private PacmanGame game;


    private Scene scene;


    private final Map<String, Image> imageCache = new HashMap<>();


    @Override
    public void setGame(PacmanGame game) {
        this.game = game;
    }


    @Override
    public void setScene(Scene scene) {
        this.scene = scene;
        scene.addEventFilter(javafx.scene.input.KeyEvent.KEY_PRESSED, event -> {
            if (game == null) return;
            switch (event.getCode()) {
                case UP    -> game.movePlayerUp();
                case DOWN  -> game.movePlayerDown();
                case LEFT  -> game.movePlayerLeft();
                case RIGHT -> game.movePlayerRight();
                default    -> { }
            }
        });
    }

    @FXML
    public void initialize() {

        gameOverLabel.setText("");

    }


    @Override
    public void initMap(GameMap map) {
        mapGrid.getChildren().clear();
        characterPane.getChildren().clear();
        gameOverLabel.setText("");

        characterPane.setPrefWidth(map.getWidth()  * TILE_SIZE);
        characterPane.setPrefHeight(map.getHeight() * TILE_SIZE);

        for (int i = 0; i < map.getHeight(); i++) {
            for (int j = 0; j < map.getWidth(); j++) {
                Tile tile = map.get(i, j);

                ImageView tileView = new ImageView();
                tileView.setFitWidth(TILE_SIZE);
                tileView.setFitHeight(TILE_SIZE);


                tileView.imageProperty().bind(
                        Bindings.createObjectBinding(
                                () -> loadImage(tile.getContent().getName()),
                                tile.contentProperty()));

                mapGrid.add(tileView, j, i);
            }
        }

        for (int i = 0; i < map.getHeight(); i++) {
            for (int j = 0; j < map.getWidth(); j++) {
                Tile tile = map.get(i, j);
                if (tile.getContent() == TileContent.PATH) {

                    ImageView gumView = new ImageView();
                    gumView.setFitWidth(TILE_SIZE);
                    gumView.setFitHeight(TILE_SIZE);
                    gumView.setLayoutX((double) j * TILE_SIZE);
                    gumView.setLayoutY((double) i * TILE_SIZE);



                    gumView.visibleProperty().bind(
                            Bindings.createBooleanBinding(
                                    () -> tile.getGum() != null,
                                    tile.gumProperty()));


                    gumView.imageProperty().bind(
                            Bindings.createObjectBinding(
                                    () -> tile.getGum() != null
                                            ? loadImage(tile.getGum().getName())
                                            : null,
                                    tile.gumProperty()));

                    characterPane.getChildren().add(gumView);
                }
            }
        }
    }



    @Override
    public void addCharacter(AbstractCharacter character) {
        ImageView charView = new ImageView(loadImage(character.getName()));
        charView.setFitWidth(TILE_SIZE);
        charView.setFitHeight(TILE_SIZE);


        charView.layoutXProperty().bind(
                character.columnProperty().multiply(TILE_SIZE));
        charView.layoutYProperty().bind(
                character.rowProperty().multiply(TILE_SIZE));

        characterPane.getChildren().add(charView);
        if (character instanceof Player) {
            playerView = charView;
        }
        if (!characterPane.getChildren().contains(charView)) {
            characterPane.getChildren().add(charView);
        }
    }


    @Override
    public void updateScore(int score) {
        scoreLabel.setText("Score : " + score);
    }

    @Override
    public void updateLives(int lives) {
        String hearts = "♥".repeat(Math.max(lives, 0));
        livesLabel.setText("Vies : " + (lives > 0 ? hearts : "☠"));
    }

    @Override
    public void showGameOver(int finalScore) {
        gameOverLabel.setText("GAME OVER  —  Score final : " + finalScore
                + "  —  Appuyez sur « Nouvelle partie » pour rejouer !");
    }


    @FXML
    private void onRestartClicked() {
        if (game != null) {
            game.restartGame();
            deadMessageLabel.setText("");
        }
    }

    private Image loadImage(String name) {
        return imageCache.computeIfAbsent(name, n -> {
            try {
                URL url = getClass().getResource(
                        "/fr/univartois/butinfo/ihm/images/" + n + ".png");
                if (url == null) {
                    throw new NoSuchElementException("Image introuvable : " + n + ".png");
                }
                return new Image(url.toExternalForm(), TILE_SIZE, TILE_SIZE, true, true);
            } catch (IllegalArgumentException e) {
                throw new NoSuchElementException("Impossible de charger l'image : " + n, e);
            }
        });
    }

    @Override
    public void showPlayerDead() {
        if (playerView != null) {
            playerView.setImage(loadImage("pacmanDead"));
        }
    }

    @FXML
    public void deadMessager(){
        String[] deadMessage = new String[]{"お","ま","え","は","も","う","死","ん","で","い","る","死"};
        int[] index = {0};
        Timeline loop = new Timeline(
                new KeyFrame(Duration.seconds(0.5), e -> {
                    if (!game.isPlayerAlive()){
                        if (index[0] < deadMessage.length) {
                            deadMessageLabel.setText(deadMessage[index[0]]);
                            index[0]++;
                        }
                    }

                }));
        loop.setCycleCount(deadMessage.length);
        loop.play();
    }

}
