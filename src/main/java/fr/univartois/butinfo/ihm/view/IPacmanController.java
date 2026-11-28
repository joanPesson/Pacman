package fr.univartois.butinfo.ihm.view;

import fr.univartois.butinfo.ihm.model.AbstractCharacter;
import fr.univartois.butinfo.ihm.model.GameMap;
import fr.univartois.butinfo.ihm.model.PacmanGame;
import javafx.scene.Scene;


public interface IPacmanController {

    void setGame(PacmanGame game);

    void setScene(Scene scene);


    void initMap(GameMap map);


    void addCharacter(AbstractCharacter character);


    void updateScore(int score);


    void updateLives(int lives);


    void showGameOver(int finalScore);
    void showPlayerDead();
    void deadMessager();
}
