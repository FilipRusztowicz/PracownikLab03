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
            System.out.println(p.toString());
        }

        for (Pracownik p : pracownicy) {
            p.podniesPensje(5.0);
        }

        for (Pracownik p : pracownicy) {
            System.out.println(p.toString());
        }
        System.out.println("==========Po stworzeniu Menadzera=============");
        Menadzer m1 = new Menadzer("Nowak", 10000.0);
        m1.zmienBonus(5000.0);

        Pracownik[] pracownicy1 = new Pracownik[6];

        // 3 Menadżerów (3 konstruktory)
        pracownicy1[0] = new Menadzer("Boss", 15000.0);
        pracownicy1[1] = new Menadzer();
        pracownicy1[2] = new Menadzer(12000.0);

        // 3 Pracowników (3 konstruktory)
        pracownicy1[3] = new Pracownik("Kowalski", 4000.0);
        pracownicy1[4] = new Pracownik();
        pracownicy1[5] = new Pracownik(3500.0);

        // Podnieś pensję każdego pracownika o 5%
        for (Pracownik p : pracownicy1) {
            p.podniesPensje(5.0);
        }

        System.out.println("==========Tablica 9 osób (Osoba[])=============");
        Osoba[] osoby = new Osoba[9];

        // 3 Pracowników (3 konstruktory)
        osoby[0] = new Pracownik("Kowalski", 4500.0);
        osoby[1] = new Pracownik();
        osoby[2] = new Pracownik(3800.0);

        // 3 Studentów (3 konstruktory)
        osoby[3] = new Student("Wiśniewski", "Automatyka");
        osoby[4] = new Student();
        osoby[5] = new Student("Mechatronika");

        // 3 Menadżerów (3 konstruktory)
        osoby[6] = new Menadzer("Boss", 20000.0);
        osoby[7] = new Menadzer();
        osoby[8] = new Menadzer(15000.0);

        for (Osoba o : osoby) {
            System.out.println("---");
            System.out.println(o.toString());
            System.out.println("Opis: " + o.getOpis());

            if (o instanceof Menadzer) {
                Menadzer m = (Menadzer) o;
                m.zmienBonus(1000.0);
                System.out.println("Metoda Menadzer: zmieniono bonus na 1000. Pensja z bonusem: " + m.getPensja());
            } else if (o instanceof Pracownik) {
                Pracownik p = (Pracownik) o;
                p.podniesPensje(7.0);
                System.out.println("Metoda Pracownik: podniesiono pensję o 7%. Nowa pensja: " + p.getPensja());
            } else if (o instanceof Student) {
                Student s = (Student) o;
                System.out.println("Metoda Student: kierunek to " + s.getKierunek());
            }
        }
    }
}
