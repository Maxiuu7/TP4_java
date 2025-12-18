/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3;

/**
 *
 * @author gabri
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class Etablissement {

    
    private String nom;
    private Article[] articles;
    private BonDepot[] bons;
    private int nbArticles;
    private int nbBons;
    
    public static final String FICHIER_BONS = "bons.txt";

    public Etablissement(String nom, int capaciteArticles, int capaciteBons) {
        this.nom = nom;
        this.articles = new Article[capaciteArticles];
        this.bons = new BonDepot[capaciteBons];
        this.nbArticles = 0;
        this.nbBons = 0;
    }

    
    private void insererTrie(Article a) {
        int i = nbArticles - 1;
        while (i >= 0 && !a.placerApres(articles[i])) {
            articles[i + 1] = articles[i];
            i--;
        }
        articles[i + 1] = a;
        nbArticles++;
    }
    public void ajouterLivre(String description, double prix, int stock,
                             String isbn, int pages) {
        insererTrie(new Livre((float) prix, description, stock, isbn, pages));
    }

    public void ajouterManuel(String description, double prix, int stock,
                              String isbn, int pages,
                              String matiere, String niveauScolaire) {
        insererTrie(new Manuels((float) prix, description, stock,
                                isbn, pages, matiere, niveauScolaire));
    }

    public void ajouterMagazine(String description, double prix, int stock,
                                String issn, String periodicite, String date) {
        LocalDate d = LocalDate.parse(date);
        insererTrie(new Magazine((float) prix, description, stock,
                                 issn, periodicite, d));
    }

    public boolean ajouterBonDepot(BonDepot b) {
        if (nbBons >= bons.length) return false;
        bons[nbBons++] = b;
        return true;
    }
    
    
public Article rechercher(String numero) {
    for (int i = 0; i < nbArticles; i++) {
        if (articles[i].getNumero().equals(numero)) {
            return articles[i];
        }
    }
    return null;
}

@Override
public String toString() {
    String s = "Etablissement : " + nom + "\n\nArticles :\n";
    for (int i = 0; i < nbArticles; i++) {
        s += articles[i].toString() + "\n";
    }

    s += "\nBons de dépôt :\n";
    for (int i = 0; i < nbBons; i++) {
        s += bons[i].toString() + "\n";
    }

    return s;
}
//TP4

public void lister() {
    if (nbArticles == 0) {
        System.out.println("Aucun article.");
        return;
    }

    for (int i = 0; i < nbArticles - 1; i++) {
        for (int j = i + 1; j < nbArticles; j++) {
            if (articles[i].getNbExemplaires() > articles[j].getNbExemplaires()) {
                Article tmp = articles[i];
                articles[i] = articles[j];
                articles[j] = tmp;
            }
        }
    }

    for (int i = 0; i < nbArticles; i++) {
        System.out.println(articles[i] + " - prix : " + articles[i].getPrixInitial() + " €");
    }
}

    public void versFichierDepots() throws IOException {
        FileWriter fich = new FileWriter(FICHIER_BONS);
        for (int i = 0; i < nbBons; i++) {
            String ch = bons[i].versFichier();
            fich.write(ch);
        }
        fich.close();
    }


public void depuisFichierDepots() throws java.io.FileNotFoundException, java.io.IOException {
    java.io.FileReader fich = new java.io.FileReader(FICHIER_BONS);
    java.io.BufferedReader br = new java.io.BufferedReader(fich);

    nbBons = 0;
    String ligneNum = br.readLine();

    while (ligneNum != null && nbBons < bons.length) {
        String ligne2 = br.readLine();
        if (ligne2 == null) break;

        String[] tab = ligne2.split("\\s*:\\s*"); //car moi jai ":" comme separateur 
        String numeroTel = tab[0];
        LocalDate dt = LocalDate.parse(tab[1]);
        int nbreLignes = Integer.valueOf(tab[2]);
        int numero = Integer.valueOf(ligneNum);

        BonDepot bd = new BonDepot(numero, numeroTel, dt, nbreLignes);

        for (int i = 0; i < nbreLignes; i++) {
            String ligneLD = br.readLine();
            if (ligneLD == null) break;

            String[] tabLD = ligneLD.split("\\s*:\\s*");
            int quantite = Integer.valueOf(tabLD[0]);
            String numArticle = tabLD[1];

            bd.ajouterLigne(numArticle, quantite);
        }

        bons[nbBons] = bd;
        nbBons++;

        ligneNum = br.readLine();
    }

    br.close();
    fich.close();
}

}