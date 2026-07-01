package com.assoc.models;

public class Investissement {

    private int id;
    private String projet;
    private double montant;
    private double rendement;
    private String date;

    public Investissement() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProjet() {
        return projet;
    }

    public void setProjet(String projet) {
        this.projet = projet;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public double getRendement() {
        return rendement;
    }

    public void setRendement(double rendement) {
        this.rendement = rendement;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getBenefice() {
        return montant * rendement / 100;
    }

    public double getMontantFinal() {
        return montant + getBenefice();
    }
}