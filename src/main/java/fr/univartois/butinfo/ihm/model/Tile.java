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

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * La classe Tile représente une tuile composant la carte du jeu Pacman.
 * Une fois créée, une telle tuile devient fixe sur la carte : c'est son
 * contenu qui change au cours du jeu, si cela s'avère nécessaire.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class Tile {

    /**
     * La ligne où cette tuile est positionnée sur la carte.
     */
    private final int row;

    /**
     * La colonne où cette tuile est positionnée sur la carte.
     */
    private final int column;

    /**
     * La propriété représentant le contenu de cette tuile.
     */
    private final ObjectProperty<TileContent> contentProperty =
            new SimpleObjectProperty<>();

    /**
     * La propriété représentant la gomme présente sur cette tuile.
     */
    private final ObjectProperty<Gum> gumProperty =
            new SimpleObjectProperty<>();

    /**
     * Construit une nouvelle instance de Tile.
     *
     * @param row La ligne où la tuile est positionnée sur la carte.
     * @param column La colonne où la tuile est positionnée sur la carte.
     */
    public Tile(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Donne la ligne où cette tuile est positionnée sur la carte.
     *
     * @return La ligne où cette tuile est positionnée sur la carte.
     */
    public int getRow()    { return row; }

    /**
     * Donne la colonne où cette tuile est positionnée sur la carte.
     *
     * @return La colonne où cette tuile est positionnée sur la carte.
     */
    public int getColumn() { return column; }

    /**
     * Donne la propriété représentant le contenu de cette tuile.
     *
     * @return La propriété du contenu de cette tuile.
     */
    public ObjectProperty<TileContent> contentProperty() { return contentProperty; }

    /**
     * Donne le contenu de cette tuile.
     *
     * @return Le contenu de cette tuile.
     */
    public TileContent getContent()            { return contentProperty.get(); }

    /**
     * Change le contenu de cette tuile.
     *
     * @param content Le nouveau contenu de cette tuile.
     */
    public void setContent(TileContent content) { contentProperty.set(content); }

    /**
     * Donne la propriété représentant la gomme présente sur cette tuile.
     *
     * @return La propriété de la gomme de cette tuile.
     */
    public ObjectProperty<Gum> gumProperty() { return gumProperty; }

    /**
     * Donne la gomme présente sur cette tuile.
     *
     * @return La gomme présente sur cette tuile.
     */
    public Gum  getGum()         { return gumProperty.get(); }

    /**
     * Modifie la gomme présente sur cette tuile.
     *
     * @param gum La nouvelle gomme à placer sur cette tuile.
     */
    public void setGum(Gum gum)  { gumProperty.set(gum); }

    /**
     * Vérifie si cette tuile est vide, c'est-à-dire que son contenu est vide.
     *
     * @return Si cette tuile est vide.
     *
     * @see TileContent#isEmpty()
     */
    public boolean isEmpty() {
        return getContent() != null && getContent().isEmpty();
    }
}
