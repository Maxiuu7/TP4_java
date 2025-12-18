package com.mycompany.tp3;

abstract class Article {
    
    protected float prixInitial;
    protected String description;
    protected int nbExemplaires;
    
    public Article(float prixInitial, String description, int nbExemplaires) {
        this.prixInitial = prixInitial;
        this.description = description;
        this.nbExemplaires = nbExemplaires;
    }
    
    // Getters
    public float getPrixInitial() {
        return prixInitial;
    }

    public String getDescription() {
        return description;
    }

    public int getNbExemplaires() {
        return nbExemplaires;
    }

    // Setters
    public void setPrixInitial(float prixInitial) {
        this.prixInitial = prixInitial;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setNbExemplaires(int nbExemplaires) {
        this.nbExemplaires = nbExemplaires;
    }

    
    public abstract String getNumero();
    
    public boolean placerApres(Article autre) {
       
        return this.getNumero().compareTo(autre.getNumero()) > 0;
    }
    
    public void ajouter(int quantite) {
        nbExemplaires += quantite;
    }
    
    public void retirer(int quantite) {
        if (this.nbExemplaires >=quantite) {
            this.nbExemplaires -= quantite;
        }
    }
    
    public String versFichier() {
    String ch = getNumero() + System.lineSeparator();
    ch += description + " : " + prixInitial + " : " + nbExemplaires;
    return ch;
}

    
    @Override
    public String toString() {
        return description + " : " + prixInitial + " € nbr expl : " + nbExemplaires ;
    }
}
