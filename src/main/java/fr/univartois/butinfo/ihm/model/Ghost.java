/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2026 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.ihm.model;

import java.util.Random;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * La classe Ghost représente les fantômes, adversaire du joueur dans le jeu Pacman.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class Ghost extends AbstractCharacter {

    /**
     * Le générateur de nombres pseudo-aléatoires utilisé pour les déplacements.
     */
    private static final Random RANDOM = new Random();

    /**
     * La couleur de ce fantôme.
     */
    private final String color;

    /**
     * La timeline d'animation de ce fantôme.
     */
    private Timeline timeline;

    /**
     * Crée une nouvelle instance de Ghost.
     *
     * @param color La couleur du fantôme.
     * @param game Le jeu Pacman auquel ce fantôme appartient.
     */
    public Ghost(String color, PacmanGame game) {
        super(Integer.MAX_VALUE, game);
        this.color = color;
    }

    /*
     * (non-Javadoc)
     *
     * @see AbstractCharacter#getName()
     */
    @Override
    public String getName() {
        return color;
    }

    /**
     * Déplace ce fantôme dans une direction aléatoire.
     */
    public void moveRandomly() {
        PacmanGame game = getGame();
        switch (RANDOM.nextInt(4)) {
            case 0 -> game.moveUp(this);
            case 1 -> game.moveDown(this);
            case 2 -> game.moveLeft(this);
            case 3 -> game.moveRight(this);
        }
    }

    /**
     * Démarre l'animation de déplacement de ce fantôme.
     */
    public void animate() {
        this.timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.5), e -> moveRandomly()));
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timeline.play();
    }

    /**
     * Arrête l'animation de déplacement de ce fantôme.
     */
    public void stopAnimation() {
        if (timeline != null) {
            timeline.stop();
        }
    }
}
