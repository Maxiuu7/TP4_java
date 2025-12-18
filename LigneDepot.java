/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3;

/**
 *
 * @author gabri
 */
public class LigneDepot {

    private String numeroArticle;          
    private int quantite;

    
    
    public LigneDepot(String numeroArticle, int quantite) {
        this.numeroArticle = numeroArticle;
        this.quantite = quantite;
    }
    
    @Override
    public String toString() {
    
        return numeroArticle + " : " + quantite +"ex.";
    }
    
    
    public String versFichier() {
        return quantite + " : " + numeroArticle + System.lineSeparator();
}

}
