package com.unibuc.pao.proiect;

class VizualizareCont extends Servicii{
    private final ContBancar cont;

    public VizualizareCont(ContBancar cont) {
        this.cont = cont;
    }

    @Override
    public void executa(){
        System.out.println("Contul: " + cont.getIban() + ", apartine lui: " + cont.getTitular().getNume() + " si are soldul: " + cont.getSold() + " lei.");
    }
}
