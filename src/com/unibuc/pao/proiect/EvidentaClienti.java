package com.unibuc.pao.proiect;

import java.util.*;

public class EvidentaClienti {
    private List<Clienti> clienti;
    private Map<String, ContBancar> conturi;
    private Map<String, CardDebit> carduriDebit;
    private Map<String, CardCredit> carduriCredit;
    private Map<String, List<Depozit>> depozite;

    public EvidentaClienti() {
        clienti = new ArrayList<>();
        conturi = new HashMap<>();
        carduriDebit = new HashMap<>();
        carduriCredit = new HashMap<>();
        depozite = new HashMap<>();
//        depozite = new TreeSet<>(Comparator.comparing((Depozit depozit) -> depozit.getSuma()));


        //Client predefinit
        Clienti client1 = new Clienti("Copilau Andrei", "1234567890123", "Str. Dantelei", "0771469060", "andrei07@gmail.com", "parola123");
        ContBancar cont1 = new ContBancar(client1, "RO123456", 5000);
        CardDebit cardDebit1 = new CardDebit("1111-2222", "12/26", cont1);
        CardCredit cardCredit1 = new CardCredit("5555-6666", "12/28", 3000, 200);

        clienti.add(client1);
        conturi.put(client1.getCnp(), cont1);
        carduriDebit.put(client1.getCnp(), cardDebit1);
        carduriCredit.put(client1.getCnp(), cardCredit1);
    }

    public boolean inregistrare(Clienti clientNou, ContBancar cont, CardDebit cardDebit, CardCredit cardCredit) {
        for (Clienti c : clienti){
            if(c.getCnp().equals(clientNou.getCnp()))
                return false;
        }
        // Salvez noile date ale clientului nou
        clienti.add(clientNou);
        conturi.put(clientNou.getCnp(), cont);
        carduriDebit.put(clientNou.getCnp(), cardDebit);
        carduriCredit.put(clientNou.getCnp(), cardCredit);
        return true;
    }

    public Clienti autentificare(String cnp, String parola) {
        for (Clienti c : clienti) {
            if (c.getCnp().equals(cnp) && c.getParola().equals(parola))
                return c;
        }
        return null;
    }

    public ContBancar getCont(String cnp) {
        return conturi.get(cnp);
    }

//    public void inregistrareCardDebit(String cnp, CardDebit cardDebit) {
//        carduriDebit.put(cnp, cardDebit);
//    }
//
//    public void inregistrareCardCredit(String cnp, CardCredit cardCredit) {
//        carduriCredit.put(cnp, cardCredit);
//    }

    public CardDebit getCardDebit(String cnp) {
        return carduriDebit.get(cnp);
    }

    public CardCredit getCardCredit(String cnp) {
        return carduriCredit.get(cnp);
    }

    public void afiseazaTotiClientii() {
        System.out.println("\n=== Lista clienti inregistrati ===");
        for (Clienti c : clienti) {
            System.out.println("- " + c.getNume() + " | CNP: " + c.getCnp());
        }
    }

    // Noi adaugate
    public void adaugaDepozit(String cnp, Depozit dep) {
        // Cauta lista de depozite pentru clientul cu cnp-ul respectiv, iar daca nu o gaseste creeaza una
        depozite.computeIfAbsent(cnp, k -> new ArrayList<>()).add(dep);
    }

    public void afiseazaDepozite(String cnp) {
        List<Depozit> listaDep = depozite.get(cnp);
        if (listaDep == null || listaDep.isEmpty()) {
            System.out.println("Nu exista depozite pentru acest client.");
            return;
        }

        System.out.println("=== Depozite pentru clientul cu CNP " + cnp + " ===");
        for (Depozit d : listaDep) {
            d.afiseazaDetalii();
        }
    }
}
