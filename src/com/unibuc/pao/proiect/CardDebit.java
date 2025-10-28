package com.unibuc.pao.proiect;

class CardDebit extends Card{
    private final ContBancar cont;

    public CardDebit(String numarCard, String dataExpirare, ContBancar cont) {
        super(numarCard, dataExpirare);
        this.cont = cont;
    }

    @Override
    public void efectueazaPlata(double suma){
        if(cont.retragere(suma)){
            System.out.println("~ Plata de " + suma + " lei a fost efectuata cu succes.");
        }
        else
            System.out.println("~ Fonduri insuficiente!");
    }
}
