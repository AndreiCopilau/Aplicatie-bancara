package com.unibuc.pao.proiect;

class Plata extends Servicii {
    private final Card card;
    private final double suma;

    public Plata(Card card, double suma) {
        this.card = card;
        this.suma = suma;
    }

    @Override
    public void executa() {
        card.efectueazaPlata(suma);
    }
}
