package org.example;

public class TestPracownik {
    public static void main(String[] args) {
        Pracownik[] pracownicy = new Pracownik[3];
        // Test konstruktora dwuargumentowego
        pracownicy[0] = new Pracownik("Kowalski", 3000.0);
        // Test konstruktora domyślnego
        pracownicy[1] = new Pracownik();
        // Test konstruktora jednoargumentowego
        pracownicy[2] = new Pracownik(5000.0);

        for (Pracownik p : pracownicy) {
            p.podniesPensje(5.0);
        }

        for (Pracownik p : pracownicy) {
            System.out.println(p.toString());
        }
    }
}
