package org.example;

public abstract class Osoba {
    protected String nazwisko;
    protected int id;
    protected static int nastepnyId = 1;

    {
        this.id = przyznajId();
    }

    private static int przyznajId() {
        int r = nastepnyId;
        nastepnyId++;
        return r;
    }

    public Osoba() {
        this.nazwisko = "Domyślne";
    }

    public Osoba(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public int getId() {
        return id;
    }

    public abstract String getOpis();

    @Override
    public String toString() {
        return getClass().getName() + " [id=" + id + ", nazwisko=" + nazwisko + "]";
    }
}
