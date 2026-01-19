package com.example.applicationtp7;

public class Plat {
    private String nom;
    private String prix;
    private int imageResId;

    public Plat(String nom, String prix, int imageResId) {
        this.nom = nom;
        this.prix = prix;
        this.imageResId = imageResId;
    }

    public String getNom() { return nom; }
    public String getPrix() { return prix; }
    public int getImageResId() { return imageResId; }
}