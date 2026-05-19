package cw3;

public class KlientKawiarni {
    private int idKlienta;
    private String imie;
    private String nazwisko;
    private String email;

    public KlientKawiarni(int idKlienta, String imie, String nazwisko, String email) {
        this.idKlienta = idKlienta;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Klient: [ID: " + idKlienta + "], " + imie + " " + nazwisko + ", email: " + email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        KlientKawiarni innyKlient = (KlientKawiarni) obj;

        return this.idKlienta == innyKlient.idKlienta || this.email.equals(innyKlient.email);



    }



}
