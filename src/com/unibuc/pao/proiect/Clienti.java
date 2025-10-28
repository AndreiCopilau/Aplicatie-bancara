package com.unibuc.pao.proiect;

import java.util.*;

public class Clienti extends Persoana {
    private final String parola;
    private final List<ContBancar> conturi;

    public Clienti(String nume, String cnp, String adresa, String telefon, String email, String parola) {
        super(nume, cnp, adresa, telefon, email);
        this.parola = parola;
        this.conturi = new ArrayList<>();
    }

    public String getParola() { return parola; }

    public void adaugaCont(ContBancar cont) {
        conturi.add(cont);
    }

    public List<ContBancar> getConturi() {
        return conturi;
    }

    public void informatiiClient(){
        System.out.println( "Nume: "  + nume + "\n" + "CNP: " + cnp + "\n" + "Adresa: " + adresa + "\n" + "Telefon: " + telefon + "\n" + "Email: " + email);
    }
}
