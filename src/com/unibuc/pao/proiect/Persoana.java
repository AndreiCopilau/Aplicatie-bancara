package com.unibuc.pao.proiect;

public class Persoana {
    protected String nume;
    protected String cnp;
    protected String adresa;
    protected String telefon;
    protected String email;

    public Persoana(String nume, String cnp, String adresa, String telefon, String email) {
        this.nume = nume;
        this.cnp = cnp;
        this.adresa = adresa;
        this.telefon = telefon;
        this.email = email;
    }

    public String getNume() {
        return nume;
    }

    public String getCnp() {
        return cnp;
    }

    public String getAdresa() {
        return adresa;
    }

    public String getTelefon() {
        return telefon;
    }

    public String getEmail() {
        return email;
    }
}
