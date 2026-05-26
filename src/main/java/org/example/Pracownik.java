package org.example;

public class Pracownik {
    private int id;
    private static int nastepnyId = 1;
    private String nazwisko="Domyślny";
    private double pensja;


    {
        this.id = przyznajId();
    }

    private static int przyznajId() {
        int r = nastepnyId;
        nastepnyId++;
        return r;
    }

    public Pracownik(String nazwisko, double pensja) {

        this.nazwisko = nazwisko;
        this.pensja = pensja;
    }

    public Pracownik() {
        this.nazwisko="Domyślny";
        this.pensja=0;
        this.id=przyznajId();
    }

    public Pracownik(double pensja) {
        this("Domyślny", pensja);
    }

   

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public String getNazwisko() {
        return this.nazwisko;
    }

    public double getPensja() {
        return this.pensja;
    }

    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public void setPensja(double pensja) {
        this.pensja = pensja;
    }

    public void podniesPensje(double procent) {
        this.pensja += this.pensja * (procent / 100.0);
    }

    @Override
    public String toString() {
        return "Pracownik [id=" + this.id + ", nazwisko=" + this.nazwisko + ", pensja=" + this.pensja + "]";
    }
}
