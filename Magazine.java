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
public class Magazine extends Article {
    
    protected String issn;
    protected String periodicite;    // "hebdomadaire", "mensuel" ou "trimestriel"
    protected LocalDate datePublication;
    
    public Magazine(float prixInitial, String description, int nbExemplaires,
                    String issn, String periodicite, LocalDate datePublication) {
        super(prixInitial, description, nbExemplaires);
        this.issn = issn;
        this.periodicite = periodicite;
        this.datePublication = datePublication;
    }
    
@Override
    public String getNumero() {
        return issn;
    }

    
    @Override
public String toString() {
    return super.toString()+ " : ISSN " + issn+ " : " + periodicite 
            + " : " + datePublication;
}

@Override
public String versFichier() {
    return super.versFichier() + " : " + periodicite + " : " + datePublication;
}


}
