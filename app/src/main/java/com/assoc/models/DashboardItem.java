package com.assoc.models;

public class DashboardItem {

    private String titre;
    private int icon;

    public DashboardItem(String titre, int icon) {
        this.titre = titre;
        this.icon = icon;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }
}