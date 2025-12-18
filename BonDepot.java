/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3;
import java.time.LocalDate;


/**
 *
 * @author gabri
 */
import java.time.LocalDate;

public class BonDepot {

    private static int prochainNumero = 1;

    private int numero;
    private String telephone;
    private LocalDate dateEmission;
    private int nbLignes;
    private LigneDepot[] lignes;

    public BonDepot(int numero, String telephone, LocalDate dateEmission, int maxLignes) {
    this.numero = numero;

    if (numero >= prochainNumero) {
        prochainNumero = numero + 1;
    }

    this.telephone = telephone;
    this.dateEmission = dateEmission;
    this.lignes = new LigneDepot[maxLignes];
    this.nbLignes = 0;
    }
    
    public BonDepot(String telephone, int maxLignes) {
    this.numero = prochainNumero++;
    this.telephone = telephone;
    this.dateEmission = LocalDate.now();
    this.lignes = new LigneDepot[maxLignes];
    this.nbLignes = 0;
}


    public boolean ajouterLigne(String numeroArticle, int quantite) {
        if (nbLignes >= lignes.length) {
            return false;
        }
        lignes[nbLignes] = new LigneDepot(numeroArticle, quantite);
        nbLignes++;
        return true;
    }

    @Override
    public String toString() {
        String res = "bon numero" + numero + " - " + telephone 
                   + " : " + dateEmission + " : " + nbLignes + " articles";

        for (int i = 0; i < nbLignes; i++) {
            res += System.lineSeparator() + lignes[i].toString();
        }
        return res;
    }
    
    public String versFichier() {
        String ch = numero + System.lineSeparator();
        ch += telephone + " : " + dateEmission + " : " + nbLignes + System.lineSeparator();
        for (int i = 0; i < nbLignes; i++) {
            ch += lignes[i].versFichier();
    }
    return ch;
}

}
