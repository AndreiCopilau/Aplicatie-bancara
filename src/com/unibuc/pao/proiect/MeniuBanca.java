package com.unibuc.pao.proiect;

import com.unibuc.pao.proiect.dao.ClientDAO;
import com.unibuc.pao.proiect.dao.ContBancarDAO;
import com.unibuc.pao.proiect.dao.CardDAO;
import com.unibuc.pao.proiect.dao.DepozitDAO;

import com.unibuc.pao.proiect.service.Audit;

import java.util.Scanner;
import java.util.*;
import java.util.Random;

public class MeniuBanca {
    Random random = new Random();

    private final Scanner scanner;
    //private final EvidentaClienti evidentaClienti;
    private Clienti clientAutentificat;
    private final SchimbValutar schimbValutar;

    public MeniuBanca(){
        scanner = new Scanner(System.in);
        //evidentaClienti = new EvidentaClienti();
        schimbValutar = new SchimbValutar();
    }

    public void meniu(){
        while(true){
            System.out.println(" === Meniu Principal ===");
            System.out.println("1. Autentificare");
            System.out.println("2. Inregistrare");
            System.out.println("3. Vizualizare clienti (admin)");
            System.out.println("4. Administrare Baza de Date");
            System.out.println("0. Iesire");

            System.out.print("Alege optiunea: ");
            int optiune = scanner.nextInt();
            scanner.nextLine();

            switch(optiune){
                case 1 -> {
                    autentificare();
                    //break;// ca sa imi apara din nou meniul principal dupa apelarea unui serviciu
                    return; // ca dupa apelarea unui serviciu sa se opreasca aplicatia
                }
                case 2 -> {
                    inregistrare();
                    return;
                }
                case 3 -> {
                    System.out.print("Introdu parola admin: ");
                    String parola = scanner.nextLine();
                    if (parola.equals("parolaadmin1")) {
                        for (Clienti c : ClientDAO.getInstance().getAllClients()) {
                            c.informatiiClient();
                            System.out.println("-------------------");
                        }
                        Audit.getInstance().logAction("Afisare clienti(admin)");
                    } else {
                        System.out.println("Acces neautorizat!");
                    }
                    return;
                }
                case 4 -> {
                    System.out.print("Introdu parola admin: ");
                    String parola = scanner.nextLine();
                    if (parola.equals("parolaadmin1")) {
                        administrareBD();
                    } else {
                        System.out.println("Acces neautorizat!");
                    }
                    return;
                }
                case 0 -> {
                    System.out.println("Iesire din aplicatie.");
                    return;
                }
                default -> System.out.println("Optiune invalida.");
            }
        }
    }

    // Functia pentru prima parte a proiectului
//    private void servicii_clienti(){
//        String cnp = clientAutentificat.getCnp();
//        //ContBancar cont = evidentaClienti.getCont(clientAutentificat.getCnp());
//        //CardCredit cardCredit = evidentaClienti.getCardCredit(cnp);
//        //CardDebit cardDebit = evidentaClienti.getCardDebit(cnp);
//
//        while(true) {
//            System.out.println("\n=== Meniu Client ===");
//            System.out.println("1. Vizualizare cont");
//            System.out.println("2. Retragere");
//            System.out.println("3. Depunere");
//            System.out.println("4. Plata cu cardul de debit");
//            System.out.println("5. Plata cu cardul de credit");
//            System.out.println("6. Deschidere depozit");
//            System.out.println("7. Schimb valutar");
//            System.out.println("8. Deconectare");
//
//            System.out.print("Alege optiunea: ");
//            int opt = scanner.nextInt();
//            scanner.nextLine();
//
//            switch (opt) {
//                case 1 -> {
//                    new VizualizareCont(cont).executa();
//                    break; // ca sa pot afisa in continuare meniul pentru clienti
//                    //return; //iese de tot din functia curenta si ma trimite din nou la autentificare
//                }
//                case 2 -> {
//                    System.out.print("Suma de retras: ");
//                    double suma = scanner.nextDouble();
//                    scanner.nextLine();
//                    new Retragere(cont, suma).executa();
//                    break;
//                }
//                case 3 -> {
//                    System.out.println("Suma de depus: ");
//                    double suma = scanner.nextDouble();
//                    scanner.nextLine();
//                    new Depunere(cont, suma).executa();
//                    break;
//                }
//                case 4 -> {
//                    System.out.print("Suma de platit: ");
//                    double suma = scanner.nextDouble();
//                    scanner.nextLine();
//                    if(cardDebit != null)
//                        new Plata(cardDebit, suma).executa();
//                    else
//                        System.out.println("Nu ai un card de debit asociat contului tau.");
//                    break;
//                }
//                case 5 -> {
//                    System.out.print("Suma de platit: ");
//                    double suma = scanner.nextDouble();
//                    scanner.nextLine();
//                    if (cardCredit != null)
//                        new Plata(cardCredit, suma).executa();
//                    else
//                        System.out.println("Nu ai un card de credit asociat contului tau.");
//                    break;
//                }
//                case 6 ->{
//                    deschideDepozit(cnp);  // Apel pentru deschiderea unui depozit
//                    break;
//                }
//                case 7 ->{
//                    schimbValutar();  // Apel pentru schimbul valutar
//                    schimbValutar.afiseazaCursValutar();
//                    break;
//                }
//
//                case 8 -> {
//                    System.out.println("Deconectare.");
//                    System.exit(0); // ies de tot din program
//                }
//                default -> System.out.println("Optiune invalida.");
//            }
//        }
//    }

    // Noua functie servicii clienti
    private void servicii_clienti() {
        String cnp = clientAutentificat.getCnp();
        int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);

        // Obtin cont
        ContBancar cont = ContBancarDAO.getInstance().getContByClientId(clientId);
        int contId = ContBancarDAO.getInstance().getContIdByClientId(clientId);

        // Obtin carduri
        List<String> carduri = CardDAO.getInstance().getCarduriByClientId(clientId);

        // Initializare cu null
        CardDebit cardDebit = null;
        CardCredit cardCredit = null;

        for (String cardStr : carduri) {
            if (cardStr.contains("debit") && cardDebit == null) {
                // Extrag datele
                String[] parts = cardStr.split(" - ");
                String numarCard = parts[1].trim();
                String dataExp = parts[2].replace("Exp: ", "").trim();

                cardDebit = new CardDebit(numarCard, dataExp, cont);
            }
            if (cardStr.contains("credit") && cardCredit == null) {
                String[] parts = cardStr.split(" - ");
                String numarCard = parts[1].trim();
                String dataExp = parts[2].replace("Exp: ", "").trim();

                // Folosim valorile default din inregistrare
                cardCredit = new CardCredit(numarCard, dataExp, 3000, 2000);
            }
        }


        while (true) {
            System.out.println("\n=== Meniu Client ===");
            System.out.println("1. Vizualizare cont");
            System.out.println("2. Retragere");
            System.out.println("3. Depunere");
            System.out.println("4. Plata cu cardul de debit");
            System.out.println("5. Plata cu cardul de credit");
            System.out.println("6. Vizualizare sold card credit");
            System.out.println("7. Deschidere depozit");
            System.out.println("8. Vizualizare depozite");
            System.out.println("9. Schimb valutar");
            System.out.println("0. Deconectare");

            System.out.print("Alege optiunea: ");
            int opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {
                case 0 -> {
                    System.out.println("Deconectare.");
                    System.exit(0);
                }
                case 1 -> {
                    if (cont != null) {
                        new VizualizareCont(cont).executa();

                        Audit.getInstance().logAction("Vizualizare cont");
                    }
                    else {
                        System.out.println("Nu ai cont bancar creat.");
                    }
                    break;
                }
                case 2 -> {
                    if (cont != null) {
                        System.out.print("Suma de retras: ");
                        double suma = scanner.nextDouble();
                        scanner.nextLine();

                        new Retragere(cont, suma).executa();

                        // Update in baza de date
                        ContBancarDAO.getInstance().updateSold(clientId, cont.getSold());

                        Audit.getInstance().logAction("Retragere");
                    } else {
                        System.out.println("Nu ai cont bancar creat.");
                    }
                    break;
                }
                case 3 -> {
                    if (cont != null) {
                        System.out.print("Suma de depus: ");
                        double suma = scanner.nextDouble();
                        scanner.nextLine();

                        new Depunere(cont, suma).executa();

                        // Update in baza de date
                        ContBancarDAO.getInstance().updateSold(clientId, cont.getSold());

                        Audit.getInstance().logAction("Depunere");
                    } else {
                        System.out.println("Nu ai cont bancar creat.");
                    }
                    break;
                }
                case 4 -> {
                    System.out.print("Suma de platit: ");
                    double suma = scanner.nextDouble();
                    scanner.nextLine();

                    if (cardDebit != null) {
                        new Plata(cardDebit, suma).executa();
                        ContBancarDAO.getInstance().updateSold(clientId, cont.getSold());

                        Audit.getInstance().logAction("Plata cu card debit");
                    } else {
                        System.out.println("Nu ai card de debit.");
                    }
                    break;
                }
                case 5 -> {
                    System.out.print("Suma de platit: ");
                    double suma = scanner.nextDouble();
                    scanner.nextLine();

                    if (cardCredit != null) {
                        new Plata(cardCredit, suma).executa();

                        // Update sold_credit in baza de date
                        CardDAO.getInstance().updateSoldCredit(clientId, cardCredit.getSoldCredit());

                        Audit.getInstance().logAction("Plata cu card credit");
                    } else {
                        System.out.println("Nu ai card de credit.");
                    }
                    break;
                }
                case 6 -> {
                    if (cardCredit != null) {
                        System.out.println("Sold card credit: " + cardCredit.getSoldCredit() + " RON");
                        System.out.println("Limita maxima card credit: " + cardCredit.getLimitaCredit() + " RON");

                        Audit.getInstance().logAction("Vizualizare sold card credit");
                    } else {
                        System.out.println("Nu ai card de credit.");
                    }
                    break;
                }
                case 7 -> {
                    deschideDepozit(cnp);
                    Audit.getInstance().logAction("Deschidere depozit");
                    break;
                }
                case 8 -> {
                    List<Depozit> depozite = DepozitDAO.getInstance().getDepoziteByClientId(clientId);
                    if (depozite.isEmpty()) {
                        System.out.println("Nu ai depozite active.");
                    } else {
                        for (Depozit d : depozite) {
                            d.afiseazaDetalii();
                            System.out.println("---------------------");
                        }
                    }
                    Audit.getInstance().logAction("Vizualizare depozite");
                    break;
                }
                case 9 -> {
                    schimbValutar();
                    schimbValutar.afiseazaCursValutar();
                    Audit.getInstance().logAction("Schimb valutar");
                    break;
                }
                default -> System.out.println("Optiune invalida.");
            }
        }
    }

    private void administrareBD() {
        while (true) {
            System.out.println("\n=== Administrare Baza de Date ===");

            System.out.println("\n--- Clienti ---");
            System.out.println("1. Adauga client");
            System.out.println("2. Modifica client (adresa, email)");
            System.out.println("3. Sterge client");
            System.out.println("4. Vizualizare clienti");

            System.out.println("\n--- Conturi bancare ---");
            System.out.println("5. Adauga cont bancar");
            System.out.println("6. Modifica sold cont bancar");
            System.out.println("7. Sterge cont bancar");
            System.out.println("8. Vizualizare cont bancar client");

            System.out.println("\n--- Carduri ---");
            System.out.println("9. Adauga card (debit/credit)");
            System.out.println("10. Modifica sold card credit");
            System.out.println("11. Sterge carduri client");
            System.out.println("12. Vizualizare carduri client");

            System.out.println("\n--- Depozite ---");
            System.out.println("13. Adauga depozit");
            System.out.println("14. Modifica perioada depozit");
            System.out.println("15. Sterge depozite client");
            System.out.println("16. Vizualizare depozite client");

            System.out.println("\n0. Deconectare");

            System.out.print("Alege optiunea: ");
            int opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {
                case 1 -> {
                    // Adauga client
                    System.out.println("\n=== Adaugare Client ===");
                    System.out.print("Nume: ");
                    String nume = scanner.nextLine();
                    System.out.print("CNP: ");
                    String cnp = scanner.nextLine();
                    System.out.print("Adresa: ");
                    String adresa = scanner.nextLine();
                    System.out.print("Telefon: ");
                    String telefon = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Parola: ");
                    String parola = scanner.nextLine();

                    Clienti clientNou = new Clienti(nume, cnp, adresa, telefon, email, parola);
                    ClientDAO.getInstance().createClient(clientNou);

                    Audit.getInstance().logAction("Adauga client - ADMIN");
                    System.out.println("~ Client adaugat cu succes!\n");
                }

                case 2 -> {
                    // Modifica client
                    System.out.println("\n=== Modifica Client ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    System.out.print("Noua adresa: ");
                    String nouaAdresa = scanner.nextLine();
                    System.out.print("Nou email: ");
                    String nouEmail = scanner.nextLine();

                    ClientDAO.getInstance().updateClient(clientId, nouaAdresa, nouEmail);
                    Audit.getInstance().logAction("Modifica client - ADMIN");
                    System.out.println("~ Client modificat cu succes!\n");
                }

                case 3 -> {
                    // Sterge client
                    System.out.println("\n=== Sterge Client ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    ClientDAO.getInstance().deleteClient(clientId);
                    Audit.getInstance().logAction("Sterge client - ADMIN");
                    System.out.println("~ Client sters cu succes!\n");
                }

                case 4 -> {
                    // Vizualizare clienti
                    System.out.println("\n=== Vizualizare Clienti ===");
                    for (Clienti c : ClientDAO.getInstance().getAllClients()) {
                        c.informatiiClient();
                        System.out.println("-------------------");
                    }
                    Audit.getInstance().logAction("Vizualizare clienti - ADMIN");
                }


                // CONT
                case 5 -> {
                    // Adauga cont
                    System.out.println("\n=== Adaugare Cont Bancar ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    String iban = "RO";
                    for (int i = 0; i < 6; i++) {
                        int cifra = random.nextInt(10);
                        iban += cifra;
                    }
                    System.out.println("IBAN generat: " + iban);

                    System.out.print("Sold initial: ");
                    double sold = scanner.nextDouble();
                    scanner.nextLine();

                    ContBancar contNou = new ContBancar(null, iban, sold);
                    ContBancarDAO.getInstance().createCont(clientId, contNou);

                    Audit.getInstance().logAction("Adauga cont bancar - ADMIN");
                    System.out.println("~ Cont bancar adaugat cu succes!\n");
                }

                case 6 -> {
                    // Modifica sold cont
                    System.out.println("\n=== Modifica Sold Cont Bancar ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    System.out.print("Noul sold: ");
                    double newSold = scanner.nextDouble();
                    scanner.nextLine();

                    ContBancarDAO.getInstance().updateSold(clientId, newSold);
                    Audit.getInstance().logAction("Modifica sold cont - ADMIN");
                    System.out.println("~ Sold cont modificat cu succes!\n");
                }

                case 7 -> {
                    // Sterge cont
                    System.out.println("\n=== Sterge Cont Bancar ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    ContBancarDAO.getInstance().deleteCont(clientId);
                    Audit.getInstance().logAction("Sterge cont bancar - ADMIN");
                    System.out.println("~ Cont bancar sters cu succes!\n");
                }

                case 8 -> {
                    // Vizualizare cont
                    System.out.println("\n=== Vizualizare Cont Bancar ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    ContBancar cont = ContBancarDAO.getInstance().getContByClientId(clientId);
                    if (cont != null) {
                        System.out.println("IBAN: " + cont.getIban());
                        System.out.println("Sold: " + cont.getSold() + " RON");
                    } else {
                        System.out.println("Clientul nu are cont bancar.");
                    }

                    Audit.getInstance().logAction("Vizualizare cont bancar - ADMIN");
                }

                // CARD
                case 9 -> {
                    // Adauga card
                    System.out.println("\n=== Adaugare Card ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    System.out.print("Tip card (debit/credit): ");
                    String tip = scanner.nextLine().toLowerCase();

                    String numarCard = (1000 + random.nextInt(9000)) + "-" + (1000 + random.nextInt(9000));
                    String dataExp = (1 + random.nextInt(12)) + "/" + (25 + random.nextInt(5));

                    if (tip.equals("debit")) {
                        int contId = ContBancarDAO.getInstance().getContIdByClientId(clientId);
                        if (contId == -1) {
                            System.out.println("Clientul nu are cont bancar. Nu se poate crea card de debit.");
                            break;
                        }
                        CardDAO.getInstance().createCard(clientId, "debit", numarCard, dataExp, 0, 0, contId);
                    } else if (tip.equals("credit")) {
                        System.out.print("Limita credit: ");
                        double limita = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("Sold credit initial: ");
                        double soldCredit = scanner.nextDouble();
                        scanner.nextLine();

                        CardDAO.getInstance().createCard(clientId, "credit", numarCard, dataExp, limita, soldCredit, null);
                    } else {
                        System.out.println("Tip card invalid!");
                        break;
                    }

                    Audit.getInstance().logAction("Adauga card - ADMIN" + tip);
                    System.out.println("~ Card adaugat cu succes!\n");
                }

                case 10 -> {
                    // Update sold credit card
                    System.out.println("\n=== Modifica Sold Card Credit ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    System.out.print("Noul sold credit: ");
                    double newSoldCredit = scanner.nextDouble();
                    scanner.nextLine();

                    CardDAO.getInstance().updateSoldCredit(clientId, newSoldCredit);
                    Audit.getInstance().logAction("Modifica sold card credit - ADMIN");
                    System.out.println("~ Sold card credit modificat cu succes!\n");
                }

                case 11 -> {
                    // Sterge carduri client
                    System.out.println("\n=== Sterge Carduri Client ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    CardDAO.getInstance().deleteCarduriByClientId(clientId);
                    Audit.getInstance().logAction("Sterge carduri - ADMIN");
                    System.out.println("~ Carduri sterse cu succes!\n");
                }

                case 12 -> {
                    // Vizualizare carduri
                    System.out.println("\n=== Vizualizare Carduri Client ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    List<String> carduri = CardDAO.getInstance().getCarduriByClientId(clientId);
                    if (carduri.isEmpty()) {
                        System.out.println("Clientul nu are carduri.");
                    } else {
                        for (String card : carduri) {
                            System.out.println(card);
                        }
                    }

                    Audit.getInstance().logAction("Vizualizare carduri - ADMIN");
                }


                // DEPOZIT
                case 13 -> {
                    // Adauga depozit
                    System.out.println("\n=== Adaugare Depozit ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    System.out.print("Suma depozit: ");
                    double suma = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Dobanda anuala (%): ");
                    double dobanda = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Perioada (luni): ");
                    int perioada = scanner.nextInt();
                    scanner.nextLine();

                    Depozit depozit = new Depozit(suma, dobanda, perioada, cnp);
                    DepozitDAO.getInstance().createDepozit(clientId, depozit);

                    Audit.getInstance().logAction("Adauga depozit - ADMIN");
                    System.out.println("~ Depozit adaugat cu succes!\n");
                }

                case 14 -> {
                    // Update perioada depozit
                    System.out.println("\n=== Modifica Perioada Depozit ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    System.out.print("Noua perioada (luni): ");
                    int newPerioada = scanner.nextInt();
                    scanner.nextLine();

                    DepozitDAO.getInstance().updatePerioada(clientId, newPerioada);
                    Audit.getInstance().logAction("Modifica perioada depozit - ADMIN");
                    System.out.println("~ Perioada depozit modificata cu succes!\n");
                }

                case 15 -> {
                    // Sterge depozite client
                    System.out.println("\n=== Sterge Depozite Client ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    DepozitDAO.getInstance().deleteDepoziteByClientId(clientId);
                    Audit.getInstance().logAction("Sterge depozite - ADMIN");
                    System.out.println("~ Depozite sterse cu succes!\n");
                }

                case 16 -> {
                    // Vizualizare depozite
                    System.out.println("\n=== Vizualizare Depozite Client ===");
                    System.out.print("CNP client: ");
                    String cnp = scanner.nextLine();
                    int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
                    if (clientId == -1) {
                        System.out.println("Clientul nu exista!");
                        break;
                    }

                    List<Depozit> depozite = DepozitDAO.getInstance().getDepoziteByClientId(clientId);
                    if (depozite.isEmpty()) {
                        System.out.println("Clientul nu are depozite.");
                    } else {
                        for (Depozit d : depozite) {
                            d.afiseazaDetalii();
                            System.out.println("---------------------");
                        }
                    }

                    Audit.getInstance().logAction("Vizualizare depozite - ADMIN");
                }
                case 0 -> {
                    System.out.println("Deconectare.");
                    System.exit(0);
                }
                default -> System.out.println("Optiune invalida.");
            }
        }

    }



    // Functia pentru prima parte a proiectului
//    private void inregistrare(){
//        // Introducere de date pentru client
//        System.out.println("\n=== Inregistrare ===");
//        System.out.print("Nume: ");
//        String nume = scanner.nextLine();
//        System.out.print("CNP: ");
//        String cnp = scanner.nextLine();
//        System.out.print("Adresa: ");
//        String adresa = scanner.nextLine();
//        System.out.print("Telefon: ");
//        String telefon = scanner.nextLine();
//        System.out.print("Email: ");
//        String email = scanner.nextLine();
//        System.out.print("Parola: ");
//        String parola = scanner.nextLine();
//
//        // CREARE CONT BANCAR
//        // Construiesc ibanul avand 'RO' la inceput si e urmat de 6 cifre
//        // Am folosit string si nu stringBuilder fiindca nu voi modifica niciodata acest iban(la stringBuilder se poate)
//        String iban = "RO";
//        for (int i = 0; i < 6; i++) {
//            int cifra = random.nextInt(10);
//            iban += cifra;
//        }
//        System.out.println("IBAN cont: " + iban);
//
//        System.out.print("Sold initial: ");
//        double sold = scanner.nextDouble();
//        scanner.nextLine();
//
//        // Creare carduri
//        String numarCardDebit = (1000 + random.nextInt(9000)) + "-" + (1000 + random.nextInt(9000));
//        String dataExpDebit = (1 + random.nextInt(12)) + "/" + (25 + random.nextInt(5));
//
//        String numarCardCredit = (1000 + random.nextInt(9000)) + "-" + (1000 + random.nextInt(9000));
//        String dataExpCredit = (1 + random.nextInt(12)) + "/" + (25 + random.nextInt(5));
//
//        // Crearea clientului, a contului si a cardurilor
//        Clienti clientNou = new Clienti(nume, cnp, adresa, telefon, email, parola);
//        ContBancar contNou = new ContBancar(clientNou, iban, sold);
//        CardDebit cardDebitNou = new CardDebit(numarCardDebit, dataExpDebit, contNou);
//        CardCredit cardCreditNou = new CardCredit(numarCardCredit, dataExpCredit, 3000, 200);
//
//        boolean succes = evidentaClienti.inregistrare(clientNou, contNou, cardDebitNou, cardCreditNou);
//        if(succes) {
////            evidentaClienti.inregistrareCardDebit(cnp, cardDebit);
////            evidentaClienti.inregistrareCardCredit(cnp, cardCredit);
//
//            System.out.println("~ Inregistrare reusita!\n");
//            clientAutentificat = clientNou;
//            servicii_clienti();
//        }
//        else {
//            System.out.println("~ CNP deja inregistrat. Inregistrare esuata.\n");
//            //inregistrare(); // Daca nu a reusit inregistrarea pot apela din nou functia sa incerc sa ma inregistrez din nou
//        }
//    }

    // Noua functie de inregistrare
    private void inregistrare() {
        // Introducere de date pentru client
        System.out.println("\n=== Inregistrare ===");
        System.out.print("Nume: ");
        String nume = scanner.nextLine();
        System.out.print("CNP: ");
        String cnp = scanner.nextLine();
        System.out.print("Adresa: ");
        String adresa = scanner.nextLine();
        System.out.print("Telefon: ");
        String telefon = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Parola: ");
        String parola = scanner.nextLine();

        Clienti clientNou = new Clienti(nume, cnp, adresa, telefon, email, parola);

        // Creare client
        com.unibuc.pao.proiect.dao.ClientDAO.getInstance().createClient(clientNou);

        // Obtin id client din DB
        int clientId = com.unibuc.pao.proiect.dao.ClientDAO.getInstance().getClientIdByCnp(cnp);

        // CREARE CONT BANCAR
        String iban = "RO";
        for (int i = 0; i < 6; i++) {
            int cifra = random.nextInt(10);
            iban += cifra;
        }
        System.out.println("IBAN cont: " + iban);

        System.out.print("Sold initial: ");
        double sold = scanner.nextDouble();
        scanner.nextLine();

        ContBancar contNou = new ContBancar(clientNou, iban, sold);

        // Creez cont
        com.unibuc.pao.proiect.dao.ContBancarDAO.getInstance().createCont(clientId, contNou);

        ContBancar contDinDB = com.unibuc.pao.proiect.dao.ContBancarDAO.getInstance().getContByClientId(clientId);

        // Creare carduri
        String numarCardDebit = (1000 + random.nextInt(9000)) + "-" + (1000 + random.nextInt(9000));
        String dataExpDebit = (1 + random.nextInt(12)) + "/" + (25 + random.nextInt(5));

        String numarCardCredit = (1000 + random.nextInt(9000)) + "-" + (1000 + random.nextInt(9000));
        String dataExpCredit = (1 + random.nextInt(12)) + "/" + (25 + random.nextInt(5));

        CardDebit cardDebitNou = new CardDebit(numarCardDebit, dataExpDebit, contNou);
        CardCredit cardCreditNou = new CardCredit(numarCardCredit, dataExpCredit, 3000, 2000);

        // Creez card de debit
        com.unibuc.pao.proiect.dao.CardDAO.getInstance().createCard(
                clientId, "debit", numarCardDebit, dataExpDebit, 0, 0, contDinDB != null ? com.unibuc.pao.proiect.dao.ContBancarDAO.getInstance().getContIdByClientId(clientId) : null
        );

        // Creez card de credit
        com.unibuc.pao.proiect.dao.CardDAO.getInstance().createCard(
                clientId, "credit", numarCardCredit, dataExpCredit, 3000, 200, null
        );

        Audit.getInstance().logAction("Inregistrare client");
        System.out.println("~ Inregistrare reusita!\n");
        clientAutentificat = clientNou;
        servicii_clienti();
    }


    private void autentificare(){
        int nr_incercari = 0;
        while (nr_incercari < 3) {
            System.out.println("\n=== Autentificare ===");
            System.out.print("CNP: ");
            String cnp = scanner.nextLine();
            System.out.print("Parola: ");
            String parola = scanner.nextLine();

            // Caut in baza de date clientul pe baza cnp-ului
            int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
            if (clientId != -1) {
                Clienti clientGasit = ClientDAO.getInstance().getClientById(clientId);
                if (clientGasit != null && clientGasit.getParola().equals(parola)) {
                    System.out.println("~ Autentificare reusita!\n");
                    Audit.getInstance().logAction("Autentificare client");
                    clientAutentificat = clientGasit;
                    servicii_clienti();
                    return;
                }
            }

            nr_incercari++;
            if (nr_incercari == 3) {
                System.out.println("~ Autentificare nereusita. Acces blocat.");
                return;
            }
            System.out.println("~ Date invalide. Incercari ramase: " + (3 - nr_incercari));
        }
//        while (nr_incercari < 3) {
//            System.out.println("\n=== Autentificare ===");
//            System.out.print("CNP: ");
//            String cnp = scanner.nextLine();
//            System.out.print("Parola: ");
//            String parola = scanner.nextLine();
//
//            //clientAutentificat = evidentaClienti.autentificare(cnp, parola);
//            int clientId = ClientDAO.getInstance().getClientIdByCnp(cnp);
//            if (clientAutentificat != null) {
//                System.out.println("~ Autentificare reusita!\n");
//                servicii_clienti();
//            } else {
//                nr_incercari += 1;
//                if (nr_incercari == 3) {
//                    System.out.println("~ Autentificare nereusita.");
//                    System.out.println("~ Accesul este blocat momentan.");
//                    return;
//                }
//                System.out.println("~ Datele de autentificare sunt invalide.");
//                System.out.println("~ Numar de incercari ramase: " + (3 - nr_incercari));
//            }
//        }
    }

    private void schimbValutar() {
        System.out.print("Introdu suma: ");
        double suma = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Introdu moneda din care doresti sa schimbi (RON, EUR, USD): ");
        String din = scanner.nextLine();
        System.out.print("Introdu moneda in care doresti sa schimbi (RON, EUR, USD): ");
        String in = scanner.nextLine();

        double sumaConvertita = schimbValutar.conversie(suma, din, in);
        if(sumaConvertita != -1) {
            System.out.println("Suma convertita: " + sumaConvertita + " " + in);
        }
    }

    // Functia pentru prima parte a proiectului
//    private void deschideDepozit(String cnp) {
//        System.out.print("Introdu suma pentru depozit: ");
//        double suma = scanner.nextDouble();
//        scanner.nextLine();
////        System.out.print("Introdu dobanda anuala (%) pentru depozit: ");
////        double dobandaAnuala = scanner.nextDouble();
////        scanner.nextLine();
//        double dobandaAnuala = 5; // dobândă fixa
//        System.out.println("Dobanda anuala setata automat: " + dobandaAnuala + "%");
//        System.out.print("Introdu perioada depozitului (in luni): ");
//        int perioadaLuni = scanner.nextInt();
//        scanner.nextLine();
//
//        Depozit depozit = new Depozit(suma, dobandaAnuala, perioadaLuni, cnp);
//        evidentaClienti.adaugaDepozit(cnp, depozit);  // Adauga depozitul clientului
//        System.out.println("Depozitul a fost creat cu succes!");
//        depozit.afiseazaDetalii();
//    }

    // Noua functie de deschidere depozit
    private void deschideDepozit(String cnp) {
        System.out.print("Introdu suma pentru depozit: ");
        double suma = scanner.nextDouble();
        scanner.nextLine();

        double dobandaAnuala = 5; // dobândă fixa
        System.out.println("Dobanda anuala setata automat: " + dobandaAnuala + "%");

        System.out.print("Introdu perioada depozitului (in luni): ");
        int perioadaLuni = scanner.nextInt();
        scanner.nextLine();

        Depozit depozit = new Depozit(suma, dobandaAnuala, perioadaLuni, cnp);

        // Salvez depozitul in baza de date
        int clientId = com.unibuc.pao.proiect.dao.ClientDAO.getInstance().getClientIdByCnp(cnp);
        com.unibuc.pao.proiect.dao.DepozitDAO.getInstance().createDepozit(clientId, depozit);

        System.out.println("Depozitul a fost creat cu succes!");
        depozit.afiseazaDetalii();
    }

}