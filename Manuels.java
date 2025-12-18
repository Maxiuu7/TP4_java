/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3;

/**
 *
 * @author gabri
 */


public class Manuels extends Livre {
    
    protected String matiere;
    protected String niveauScolaire;
    
    public Manuels(float prixInitial, String description, int nbExemplaires,
                  String isbn, int nbPages,
                  String matiere, String niveauScolaire) {
        super(prixInitial, description, nbExemplaires, isbn, nbPages);
        this.matiere = matiere;
        this.niveauScolaire = niveauScolaire;
    }
    
   

    @Override
    public String toString() {
        
        return super.toString() + " - " + matiere + " - " + niveauScolaire;
    }
    
    @Override
    public String versFichier() {
        return super.versFichier() + " : " + matiere + " : " + niveauScolaire;
}

}

