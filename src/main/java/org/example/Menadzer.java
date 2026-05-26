package org.example;

public class Menadzer extends Pracownik{
    private Double bonus;

    public void zmienBonus(double bonus){
        this.bonus=bonus;
    }

    public double getPensja(){
        return super.getPensja()+bonus;
    }

    public Double getBonus() {
        return bonus;
    }

    public Menadzer(String nazwisko, double pensja) {
        super(nazwisko, pensja);
        this.bonus=0.0;
    }

    public Menadzer() {
        super();
        this.bonus=0.0;
    }

    public Menadzer(double pensja) {
        super(pensja);
        this.bonus=0.0;
    }
}
