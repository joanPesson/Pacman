package fr.univartois.butinfo.ihm.model;

import fr.univartois.butinfo.ihm.view.IPacmanController;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class PacmanGame {


    public static final int MAP_HEIGHT = 15;


    public static final int MAP_WIDTH = 19;

    private static final int NB_GHOSTS = 4;

    private static final String[] GHOST_COLORS = { "red", "pink", "blue", "orange" };

    private IPacmanController controller;

    private GameMap map;

    private Player player;


    private final List<Ghost> ghosts = new ArrayList<>();

    private int score;

    private static final Random RANDOM = new Random();

    public void setController(IPacmanController controller) {
        this.controller = controller;
    }

    public void startGame() {
        stopAllGhosts();
        ghosts.clear();
        score = 0;
        map = GameMapFactory.createMapWithRandomWalls(MAP_HEIGHT, MAP_WIDTH);

        for (Tile tile : map.getEmptyTiles()) {
            tile.setGum(Gum.PACGUM);
        }

        controller.initMap(map);

        player = new Player(this);
        placeCharacter(player);
        controller.addCharacter(player);
        player.isPacmanAlive = true;


        for (int i = 0; i < NB_GHOSTS; i++) {
            Ghost ghost = new Ghost(GHOST_COLORS[i], this);
            ghosts.add(ghost);
            placeCharacter(ghost);
            controller.addCharacter(ghost);
            ghost.animate();
        }

        controller.updateScore(score);
        controller.updateLives(player.getHealth());
    }

    public void restartGame() {
        startGame();
    }

    public void placeCharacter(AbstractCharacter character) {
        List<Tile> emptyTiles = map.getEmptyTiles();
        Tile tile = emptyTiles.get(RANDOM.nextInt(emptyTiles.size()));
        character.setPosition(tile.getRow(), tile.getColumn());
    }


    public void moveUp(AbstractCharacter character) {
        int newRow = character.getRow() - 1;
        int col    = character.getColumn();
        if (map.isOnMap(newRow, col) && map.get(newRow, col).isEmpty()) {
            character.setPosition(newRow, col);
            afterMove(character, map.get(newRow, col));
        }
    }

    public void moveDown(AbstractCharacter character) {
        int newRow = character.getRow() + 1;
        int col    = character.getColumn();
        if (map.isOnMap(newRow, col) && map.get(newRow, col).isEmpty()) {
            character.setPosition(newRow, col);
            afterMove(character, map.get(newRow, col));
        }
    }

    public void moveLeft(AbstractCharacter character) {
        int row    = character.getRow();
        int newCol = character.getColumn() - 1;
        if (map.isOnMap(row, newCol) && map.get(row, newCol).isEmpty()) {
            character.setPosition(row, newCol);
            afterMove(character, map.get(row, newCol));
        }
    }

    public void moveRight(AbstractCharacter character) {
        int row    = character.getRow();
        int newCol = character.getColumn() + 1;
        if (map.isOnMap(row, newCol) && map.get(row, newCol).isEmpty()) {
            character.setPosition(row, newCol);
            afterMove(character, map.get(row, newCol));
        }
    }

    public void movePlayerUp()    { moveUp(player);    }

    public void movePlayerDown()  { moveDown(player);  }

    public void movePlayerLeft()  { moveLeft(player);  }

    public void movePlayerRight() { moveRight(player); }


    private void afterMove(AbstractCharacter character, Tile tile) {
        if (character == player) {
            collectGum(tile);
            checkGhostCollision();
        } else {
            checkGhostCollision();
        }
    }


    private void collectGum(Tile tile) {
        if (tile.getGum() != null && player.isPacmanAlive) {
            score++;
            player.addScore(1);
            tile.setGum(null);
            controller.updateScore(score);
        }
    }


    private void checkGhostCollision() {
        for (Ghost ghost : ghosts) {
            if (ghost.getRow() == player.getRow()
                    && ghost.getColumn() == player.getColumn()) {
                playerLosesLife();
                return;
            }
        }
    }


    private void playerLosesLife() {
        player.decHealth();
        controller.updateLives(player.getHealth());
        if (player.getHealth() <= 0) {
            stopAllGhosts();
            player.isPacmanAlive = false;
            controller.showPlayerDead();
            controller.deadMessager();
            controller.showGameOver(score);
        } else {
            placeCharacter(player);
        }
    }

    private void stopAllGhosts() {
        for (Ghost ghost : ghosts) {
            ghost.stopAnimation();
        }
    }

    public boolean isPlayerAlive() {return player.isPacmanAlive;}
}
