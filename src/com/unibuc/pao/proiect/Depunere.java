package com.unibuc.pao.proiect;

class Depunere extends Servicii{
    private final ContBancar cont;
    private final double suma;

    public Depunere(ContBancar cont, double suma){
        this.cont = cont;
        this.suma = suma;
    }

    @Override
    public void executa() {
        cont.depunere(suma);
        System.out.println("~ Banii s-au depus cu succes in cont.");
        System.out.println("~ Sold-ul curent dupa depunere: " + cont.getSold());
    }
}
