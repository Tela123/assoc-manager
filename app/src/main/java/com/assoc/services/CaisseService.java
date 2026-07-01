package com.assoc.services;

import com.assoc.models.Caisse;

public class CaisseService {

    private Caisse caisse;

    public CaisseService(Caisse caisse) {
        this.caisse = caisse;
    }

    // Entrée d'argent
    public void addMoney(double montant) {
        caisse.setSolde(caisse.getSolde() + montant);
    }

    // Sortie d'argent
    public void removeMoney(double montant) {
        caisse.setSolde(caisse.getSolde() - montant);
    }

    public double getSolde() {
        return caisse.getSolde();
    }
}