package com.unibuc.pao.proiect;

abstract class Card {
    protected String numarCard;
    protected String dataExpirare;

    public Card(String numarCard, String dataExpirare) {
        this.numarCard = numarCard;
        this.dataExpirare = dataExpirare;
    }

    public abstract void efectueazaPlata(double suma);
}
