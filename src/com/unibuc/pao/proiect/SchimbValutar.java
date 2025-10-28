package com.unibuc.pao.proiect;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class SchimbValutar {
    private final Map<String, Double> cursValutar; // raportat la 1 RON

    public SchimbValutar() {
//        cursValutar = new HashMap<>();
        cursValutar = new TreeMap<>(); // Sortare dupa cheie
        cursValutar.put("RON", 1.0);
        cursValutar.put("EUR", 4.95);
        cursValutar.put("USD", 4.60);
    }

    public double conversie(double suma, String din, String in) {
        if (!cursValutar.containsKey(din) || !cursValutar.containsKey(in)) {
            System.out.println("Moneda invalida!");
            return -1;
        }
        double sumaInRon = suma * cursValutar.get(din); // transformam in RON
        return Math.round((sumaInRon / cursValutar.get(in)) * 100.0) / 100.0;
    }

    public void afiseazaCursValutar() {
        System.out.println("Cursuri valutare:");
        for (Map.Entry<String, Double> entry : cursValutar.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
