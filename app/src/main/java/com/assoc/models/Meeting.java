package com.assoc.models;

public class Meeting {

    private int id;
    private String titre;
    private String date;
    private String heure;
    private String lieu;
    private String ordreJour;

    public Meeting() {
    }

    public Meeting(int id, String titre, String date,
                   String heure, String lieu,
                   String ordreJour) {
        this.id = id;
        this.titre = titre;
        this.date = date;
        this.heure = heure;
        this.lieu = lieu;
        this.ordreJour = ordreJour;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public String getOrdreJour() {
        return ordreJour;
    }


    public void setOrdreJour(String ordreJour) {
        this.ordreJour = ordreJour;
    }
}