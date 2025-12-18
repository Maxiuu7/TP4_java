/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3;

/**
 *
 * @author gabri
 */
public class Livre extends Article {
    
    protected String isbn;
    protected int nbPages;
    
    public Livre(float prixInitial, String description, int nbExemplaires,String isbn,int nbPages){
        super(prixInitial,description,nbExemplaires);
        this.isbn = isbn;
        this.nbPages = nbPages; 
    
    }
    @Override
    public String getNumero(){
        return isbn;
        
    }
    
    @Override
    public String versFichier() {
        return super.versFichier() + " : " + nbPages;
}

    
    @Override
    public String toString() {
        return super.toString() + "- ISBN:" + isbn + "-" +nbPages +"Pages" ;
    }
    
}
