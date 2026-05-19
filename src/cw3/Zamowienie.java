package cw3;

import java.util.ArrayList;

public class Zamowienie {
    private int numerZamowienia;
    private KlientKawiarni klient;
    private ArrayList<ProduktMenu> produkty;
    private boolean oplacone;
    private static int kolejnyNumer = 1;

    public Zamowienie(KlientKawiarni klient) {
        this.klient = klient;
        this.produkty = new ArrayList<>();
        this.oplacone = false;
        this.numerZamowienia = kolejnyNumer;
        kolejnyNumer++;

    }
    public void dodajProdukt(ProduktMenu produkt) {
        this.produkty.add(produkt);
    }
    public double policzWartosc() {
        double suma = 0;
        for (int i =0; i<produkty.size(); i++) {
            suma += produkty.get(i).getCena();
        } return suma;
    }

    public int policzLiczbeProduktow() {
        return produkty.size();
    }

    public void oznaczJakoOplacone() {
        this.oplacone = true;
    }

    @Override
    public String toString() {
        return "Zamownie nr: " + numerZamowienia + ", klient: " + klient + ", czy oplacone: " + oplacone + ", Produkty: " + produkty;
    }

}
