package com.unibuc.pao.proiect;

class Retragere extends Servicii{
    private final ContBancar cont;
    private double suma;

    public Retragere(ContBancar cont, double suma) {
        this.cont = cont;
        this.suma = suma;
    }

    @Override
    public void executa(){
        if(cont.retragere(suma)) {
            System.out.println("~ S-a realizat cu succes operatiunea.");
            System.out.println("~ Sold-ul curent dupa retragere: " + cont.getSold());
        }
        else
            System.out.println("~ Fonduri insuficiente!");
    }
}
