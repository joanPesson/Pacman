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

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * La classe AbstractCharacter est la classe parente des différents personnages pouvant se
 * déplacer dans le jeu Pacman.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public abstract class AbstractCharacter {

    /**
     * La ligne où se trouve ce personnage.
     */
    private final IntegerProperty rowProperty    = new SimpleIntegerProperty();

    /**
     * La colonne où se trouve ce personnage.
     */
    private final IntegerProperty columnProperty = new SimpleIntegerProperty();

    /**
     * Les points de vie restants pour ce personnage.
     */
    private int health;

    /**
     * Le jeu Pacman auquel ce personnage appartient.
     */
    private final PacmanGame game;

    /**
     * Crée une nouvelle instance de AbstractCharacter.
     *
     * @param initialHealth Les points de vie initiaux du personnage.
     * @param game Le jeu Pacman auquel ce personnage appartient.
     */
    protected AbstractCharacter(int initialHealth, PacmanGame game) {
        this.health = initialHealth;
        this.game   = game;
    }

    /**
     * Donne le nom de ce personnage.
     *
     * @return Le nom de ce personnage.
     */
    public abstract String getName();

    /**
     * Donne la propriété représentant la ligne où se trouve ce personnage.
     *
     * @return La propriété de la ligne où se trouve ce personnage.
     */
    public IntegerProperty rowProperty()    { return rowProperty; }

    /**
     * Donne la propriété représentant la colonne où se trouve ce personnage.
     *
     * @return La propriété de la colonne où se trouve ce personnage.
     */
    public IntegerProperty columnProperty() { return columnProperty; }

    /**
     * Donne la ligne où se trouve ce personnage.
     *
     * @return La ligne où se trouve ce personnage.
     */
    public int getRow()    { return rowProperty.get(); }

    /**
     * Donne la colonne où se trouve ce personnage.
     *
     * @return La colonne où se trouve ce personnage.
     */
    public int getColumn() { return columnProperty.get(); }

    /**
     * Modifie la position de ce personnage.
     *
     * @param row La ligne où se trouve maintenant ce personnage.
     * @param column La colonne où se trouve maintenant ce personnage.
     */
    public void setPosition(int row, int column) {
        rowProperty.set(row);
        columnProperty.set(column);
    }

    /**
     * Donne les points de vie restants pour ce personnage.
     *
     * @return Les points de vie restants pour ce personnage.
     */
    public int  getHealth()  { return health; }

    /**
     * Augmente les points de vie de ce personnage.
     */
    public void incHealth()  { health++;       }

    /**
     * Diminue les points de vie de ce personnage.
     */
    public void decHealth()  { health--;       }

    /**
     * Donne le jeu Pacman auquel ce personnage appartient.
     *
     * @return Le jeu Pacman auquel ce personnage appartient.
     */
    public PacmanGame getGame() { return game; }
}
