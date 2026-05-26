package org.example;

import java.util.Random;
import java.util.random.RandomGenerator;

public class Pracownik extends Osoba {
    private double pensja;

    public Pracownik(String nazwisko, double pensja) {
        super(nazwisko);
        this.pensja = pensja;
    }

    public Pracownik() {
        super();
        this.pensja = 0;
    }

    public Pracownik(double pensja) {
        super();
        this.pensja = pensja;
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

    public void setPensja(double pensja) {
        this.pensja = pensja;
    }

    public void podniesPensje(double procent) {
        this.pensja += this.pensja * (procent / 100.0);
    }

    @Override
    public String toString() {
        return super.toString() + " Pracownik [pensja=" + this.pensja + "]";
    }

    @Override
    public String getOpis() {
        return "Pracownik z pensją: " + getPensja();
    }
}
