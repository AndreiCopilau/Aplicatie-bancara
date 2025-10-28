package com.unibuc.pao.proiect;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Depozit {
    private double suma;
    private double dobandaAnuala; // în procente
    private int perioadaLuni;
    private LocalDate dataCrearii;
    private String cnpClient;

    public Depozit(double suma, double dobandaAnuala, int perioadaLuni, String cnpClient) {
        this.suma = suma;
        this.dobandaAnuala = dobandaAnuala;
        this.perioadaLuni = perioadaLuni;
        this.dataCrearii = LocalDate.now();
        this.cnpClient = cnpClient;
    }

    public double calculeazaCastig() {
        return suma + (suma * dobandaAnuala * perioadaLuni) / (12 * 100);
    }

    public void afiseazaDetalii() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("\n=== Detalii Depozit ===");
        System.out.println("CNP client: " + cnpClient);
        System.out.println("Suma depusa: " + suma + " RON");
        System.out.println("Dobanda anuala: " + dobandaAnuala + "%");
        System.out.println("Perioada: " + perioadaLuni + " luni");
        System.out.println("Data creare: " + dataCrearii.format(formatter));
        System.out.println("Data scadenta: " + dataCrearii.plusMonths(perioadaLuni).format(formatter));
    }

    public String getCnpClient() {
        return cnpClient;
    }

    public double getSuma() {
        return suma;
    }

    public double getDobandaAnuala() {
        return dobandaAnuala;
    }

    public int getPerioadaLuni() {
        return perioadaLuni;
    }

    public LocalDate getDataCrearii() {
        return dataCrearii;
    }
}

