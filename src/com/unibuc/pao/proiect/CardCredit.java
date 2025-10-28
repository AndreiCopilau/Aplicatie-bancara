package com.unibuc.pao.proiect;

class CardCredit extends Card {
    private final double limitaCredit;
    private double soldCredit;
    //private double dobanda;

    public CardCredit(String numarCard, String dataExpirare, double limitaCredit, double soldCredit) {
        super(numarCard, dataExpirare);
        this.limitaCredit = limitaCredit;
        this.soldCredit = soldCredit;
    }

    @Override
    public void efectueazaPlata(double suma) {
        if(suma <= limitaCredit){
            soldCredit -= suma;
            System.out.println("~ Plata de " + suma + " lei a fost efectuata cu succes.");
        }
        else
            System.out.println("~ Limita de card depasita!");
    }

    public double getSoldCredit() {
        return soldCredit;
    }

    public double getLimitaCredit() {
        return limitaCredit;
    }
}
