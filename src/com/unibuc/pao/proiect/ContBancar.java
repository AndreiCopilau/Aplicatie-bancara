package com.unibuc.pao.proiect;

public class ContBancar {
    private final Clienti titular;
    private final String iban;
    private double sold;

    public ContBancar(Clienti titular, String iban, double sold){
        this.titular = titular;
        this.iban = iban;
        this.sold = sold;
    }

    public Clienti getTitular() {
        return titular;
    }
    public String getIban(){
        return iban;
    }
    public double getSold(){
        return sold;
    }

    public void depunere(double suma){
        sold += suma;
//        System.out.println("Sold-ul curent dupa depunere: " + sold);
    }

    public boolean retragere(double suma){
        if(suma <= sold){
            sold -= suma;
//            System.out.println("S-a realizat cu succes operatiunea.");
//            System.out.println("Sold-ul curent dupa retragere: " + sold);
            return true;
        }
        return false;
//        else
//            System.out.println("Fonduri insuficiente!");
    }
}
