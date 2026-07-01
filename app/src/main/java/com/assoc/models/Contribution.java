package com.assoc.models;

public class Contribution {

    private int id;
    private int memberId;
    private double montant;
    private String datePaiement;
    private String periode;
    private String statut;

    public Contribution() {
    }

    public Contribution(int id,
                        int memberId,
                        double montant,
                        String datePaiement,
                        String periode,
                        String statut) {

        this.id = id;
        this.memberId = memberId;
        this.montant = montant;
        this.datePaiement = datePaiement;
        this.periode = periode;
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(String datePaiement) {
        this.datePaiement = datePaiement;
    }

    public String getPeriode() {
        return periode;
    }

    public void setPeriode(String periode) {
        this.periode = periode;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}