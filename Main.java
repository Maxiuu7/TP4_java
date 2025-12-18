package com.mycompany.tp3;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Livre livre = new Livre(20, "Roman ", 10, "3742070643028", 480);
        Manuels manuel = new Manuels(30, "Manuel de maths", 5, "978210751351", 350, "Maths", "Terminale");
        Magazine magazine = new Magazine(6, "People", 20, "1234-5678", "mensuel", LocalDate.parse("2025-11-28"));

        System.out.println("toString()");
        System.out.println(livre);
        System.out.println(manuel);
        System.out.println(magazine);

        System.out.println("\nversFichier() des articles");
        System.out.println(livre.versFichier());
        System.out.println();
        System.out.println(manuel.versFichier());
        System.out.println();
        System.out.println(magazine.versFichier());

        BonDepot bd = new BonDepot("0612345678", 5);
        bd.ajouterLigne(livre.getNumero(), 10);
        bd.ajouterLigne(manuel.getNumero(), 20);

        System.out.println("\nversFichier() du BonDepot");
        System.out.println(bd.versFichier());

        Etablissement e1 = new Etablissement("Boutique apple paris", 40, 50);
        e1.ajouterBonDepot(bd);

        try {
            e1.versFichierDepots();
            System.out.println("\n ecriture ok");
        } catch (Exception ex) {
            System.out.println("\nErreur écriture  ");
        }

        Etablissement e2 = new Etablissement("Boutique apple paris 12", 20, 20);

        try {
            e2.depuisFichierDepots();
            System.out.println("\n lecture ok");
        } catch (Exception ex) {
            System.out.println("\nErreur écriture  ");
        }

        System.out.println("\n Etablissement lu avec depuis fichier");
        System.out.println(e2);
    }
}
