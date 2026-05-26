package org.example;

public class Student extends Osoba {
    private String kierunek;

    public Student(String nazwisko, String kierunek) {
        super(nazwisko);
        this.kierunek = kierunek;
    }

    public Student() {
        super();
        this.kierunek = "Nieznany";
    }

    public Student(String kierunek) {
        super();
        this.kierunek = kierunek;
    }

    public String getKierunek() {
        return kierunek;
    }

    public void setKierunek(String kierunek) {
        this.kierunek = kierunek;
    }

    @Override
    public String getOpis() {
        return "Student kierunku: " + kierunek;
    }

    @Override
    public String toString() {
        return super.toString() + " Student [kierunek=" + kierunek + "]";
    }
}
