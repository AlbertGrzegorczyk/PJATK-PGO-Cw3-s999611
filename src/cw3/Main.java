package cw3;

public class Main {
    public static void main(String[] args) {

        ProduktMenu p1 = new ProduktMenu("P01", "Kawa czarna", 10, "kawa");
        ProduktMenu p2 = new ProduktMenu("P02", "Kawa mleczna", 12, "kawa");
        ProduktMenu p3 = new ProduktMenu("P03", "baton", 4, "przekaska");
        ProduktMenu p4 = new ProduktMenu("P04", "ciasto malinowe", 15, "ciasta");
        ProduktMenu p5 = new ProduktMenu("P05", "murzynek", 13, "ciasta");

        KlientKawiarni klient1 = new KlientKawiarni(001, "Kuba", "Kluska", "k.k@gmail.com");
        KlientKawiarni klient2 = new KlientKawiarni(002, "Marcin", "Zboj", "m.z@gmail.com");
        KlientKawiarni klient3 = new KlientKawiarni(003, "Bonifacy", "Kulogon", "b.k@gmail.com");

        Zamowienie zamowienie1 = new Zamowienie(klient1);
        zamowienie1.dodajProdukt(p2);
        zamowienie1.dodajProdukt(p3);

        Zamowienie zamowienie2 = new Zamowienie(klient2);
        zamowienie2.dodajProdukt(p4);
        zamowienie2.dodajProdukt(p5);

        System.out.println(klient1);
        System.out.println(zamowienie1);
        System.out.println("Łączna wartość: " + zamowienie1.policzWartosc() + " zł");
        System.out.println("Liczba pozycji: " + zamowienie1.policzLiczbeProduktow());


        System.out.println(klient2);
        System.out.println(zamowienie2);
        System.out.println("Łączna wartość: " + zamowienie2.policzWartosc() + " zł");
        System.out.println("Liczba pozycji: " + zamowienie2.policzLiczbeProduktow());

        System.out.println("Liczba produktów utworzonych w systemie: " + ProduktMenu.getLiczbaProduktow());

        ProduktMenu kopiap1 = new ProduktMenu("P01", "czarna kawa", 10, "kawa");
        System.out.println(p1.equals(kopiap1));

        zamowienie1.oznaczJakoOplacone();
        System.out.println(zamowienie1);

        zamowienie2.oznaczJakoOplacone();
        System.out.println(zamowienie2);
    }
}
