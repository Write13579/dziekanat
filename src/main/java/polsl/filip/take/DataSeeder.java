package polsl.filip.take;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import polsl.filip.take.model.Kierunek;
import polsl.filip.take.model.Oceny;
import polsl.filip.take.model.Prowadzacy;
import polsl.filip.take.model.Przedmioty;
import polsl.filip.take.model.PrzedmiotyProwadzacy;
import polsl.filip.take.model.Studenci;
import polsl.filip.take.repository.KierunekRepository;
import polsl.filip.take.repository.OcenyRepository;
import polsl.filip.take.repository.ProwadzacyRepository;
import polsl.filip.take.repository.PrzedmiotyProwadzacyRepository;
import polsl.filip.take.repository.PrzedmiotyRepository;
import polsl.filip.take.repository.StudenciRepository;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            KierunekRepository kierunekRepository,
            ProwadzacyRepository prowadzacyRepository,
            PrzedmiotyRepository przedmiotyRepository,
            StudenciRepository studenciRepository,
            PrzedmiotyProwadzacyRepository ppRepository,
            OcenyRepository ocenyRepository) {

        return args -> {
            if (kierunekRepository.count() > 0
                    || prowadzacyRepository.count() > 0
                    || przedmiotyRepository.count() > 0
                    || studenciRepository.count() > 0
                    || ppRepository.count() > 0
                    || ocenyRepository.count() > 0) {
                return;
            }

            // ===== Kierunki =====
            Kierunek inf = kierunek("Informatyka",
                    "Wydział Automatyki, Elektroniki i Informatyki", "I", "Stacjonarny", 7);

            Kierunek mat = kierunek("Matematyka Stosowana",
                    "Wydział Matematyki Stosowanej", "I", "Stacjonarny", 6);


            kierunekRepository.saveAll(List.of(inf, mat));

            // ===== Prowadzący (ta sama katedra, różne tytuły) =====
            Prowadzacy p1 = prowadzacy("Anna", "Nowak", "dr",
                    "anna.nowak@polsl.pl", "500100200", "Katedra Informatyki");
            Prowadzacy p2 = prowadzacy("Piotr", "Kowalski", "dr hab.",
                    "piotr.kowalski@polsl.pl", "500300400", "Katedra Informatyki");
            prowadzacyRepository.saveAll(List.of(p1, p2));

            // ===== Przedmioty (po 2 na kierunek) =====
            Przedmioty i1 = przedmiot("INF101", "Programowanie 1", 6, "Wykład", 30, 1, inf);
            Przedmioty i2 = przedmiot("INF505", "Systemy Rozproszone", 5, "Laboratorium", 30, 5, inf);

            Przedmioty m1 = przedmiot("MAT101", "Analiza Matematyczna", 6, "Wykład", 45, 1, mat);
            Przedmioty m2 = przedmiot("MAT301", "Statystyka", 5, "Ćwiczenia", 30, 3, mat);


            przedmiotyRepository.saveAll(List.of(i1, i2, m1, m2));

            // ===== Studenci (3 na kierunek = 9) =====
            Studenci sInf1 = student("s10001", "Jan", "Kowalczyk", "90010112345", "jan.kowalczyk@student.polsl.pl", inf);
            Studenci sInf2 = student("s10002", "Ola", "Maj", "90010212346", "ola.maj@student.polsl.pl", inf);
            Studenci sInf3 = student("s10003", "Marek", "Lis", "90010312347", "marek.lis@student.polsl.pl", inf);

            Studenci sMat1 = student("s20001", "Ewa", "Krawczyk", "90010412348", "ewa.krawczyk@student.polsl.pl", mat);
            Studenci sMat2 = student("s20002", "Tomek", "Bak", "90010512349", "tomek.bak@student.polsl.pl", mat);
            Studenci sMat3 = student("s20003", "Iga", "Wojcik", "90010612340", "iga.wojcik@student.polsl.pl", mat);

            studenciRepository.saveAll(List.of(
                    sInf1, sInf2, sInf3,
                    sMat1, sMat2, sMat3
            ));

            // ===== Przypisania przedmiot-prowadzący =====
            PrzedmiotyProwadzacy ppI1 = pp("2025-2026", "zimowy", i1, p1);
            PrzedmiotyProwadzacy ppI2 = pp("2025-2026", "letni",  i2, p2);
            PrzedmiotyProwadzacy ppM1 = pp("2025-2026", "zimowy", m1, p2);
            PrzedmiotyProwadzacy ppM2 = pp("2025-2026", "letni",  m2, p1);

            ppRepository.saveAll(List.of(ppI1, ppI2, ppM1, ppM2));

            // ===== Oceny =====
            // Warunek: seedujemy tylko 2x ndst, aby 3. ocenę dodać przez Swagger i sprawdzić automatyczną zmianę statusu.
            Oceny o1 = ocena(2.0, LocalDate.now().minusDays(20), 1, "kolokwium", "ndst-1", sInf1, ppI1);
            Oceny o2 = ocena(2.0, LocalDate.now().minusDays(16), 2, "kolokwium", "ndst-2", sInf1, ppI1);

            // Niezaliczone u danego prowadzącego z danego przypisania (ppI1): drugi student też ma ndst.
            Oceny o3 = ocena(2.0, LocalDate.now().minusDays(5), 1, "kolokwium", "ndst", sInf3, ppI1);

            // Srednia i srednia wazona (dla sInf2):
            // INF101 (ECTS 6) = 3.0 oraz INF505 (ECTS 5) = 5.0
            // zwykla: 4.0, wazona: (3*6 + 5*5)/(6+5) = 3.91
            Oceny o4 = ocena(3.0, LocalDate.now().minusDays(10), 1, "kolokwium", "zaliczone", sInf2, ppI1);
            Oceny o5 = ocena(5.0, LocalDate.now().minusDays(3), 1, "projekt", "bardzo dobrze", sInf2, ppI2);

            // Blokada edycji po 14 dniach (stara ocena) i pozytywny przypadek edycji (swieza ocena).
            Oceny o6 = ocena(4.0, LocalDate.now().minusDays(25), 1, "egzamin", "stara-ocena", sMat1, ppM1);
            Oceny o7 = ocena(4.5, LocalDate.now().minusDays(4), 1, "cwiczenia", "swieza-ocena", sMat2, ppM2);

            ocenyRepository.saveAll(List.of(o1, o2, o3, o4, o5, o6, o7));
        };
    }

    private Kierunek kierunek(String nazwa, String wydzial, String stopien, String tryb, int semestry) {
        Kierunek k = new Kierunek();
        k.setNazwa(nazwa);
        k.setWydzial(wydzial);
        k.setStopien(stopien);
        k.setTryb(tryb);
        k.setLiczbaSemestrow(semestry);
        return k;
    }

    private Prowadzacy prowadzacy(String imie, String nazwisko, String tytul, String email, String tel, String katedra) {
        Prowadzacy p = new Prowadzacy();
        p.setImie(imie);
        p.setNazwisko(nazwisko);
        p.setTytulNaukowy(tytul);
        p.setEmail(email);
        p.setTelefon(tel);
        p.setKatedra(katedra);
        return p;
    }

    private Przedmioty przedmiot(String kod, String nazwa, int ects, String forma, int godz, int semestr, Kierunek k) {
        Przedmioty p = new Przedmioty();
        p.setKodPrzedmiotu(kod);
        p.setNazwa(nazwa);
        p.setEcts(ects);
        p.setForma(forma);
        p.setLiczbaGodzin(godz);
        p.setSemestr(semestr);
        p.setKierunek(k);
        return p;
    }

    private Studenci student(String album, String imie, String nazwisko, String pesel, String email, Kierunek kierunek) {
        Studenci s = new Studenci();
        s.setNrAlbumu(album);
        s.setImie(imie);
        s.setNazwisko(nazwisko);
        s.setPesel(pesel);
        s.setEmail(email);
        s.setTelefon("500000000");
        s.setDataUrodzenia(LocalDate.of(2000, 1, 1));
        s.setAdres("Gliwice");
        s.setRokStudiow(1);
        s.setStatus("aktywny");
        s.setDataImmatrykulacji(LocalDate.of(2025, 10, 1));
        s.setKierunek(kierunek);
        return s;
    }

    private PrzedmiotyProwadzacy pp(String rok, String semestr, Przedmioty przedmiot, Prowadzacy prowadzacy) {
        PrzedmiotyProwadzacy x = new PrzedmiotyProwadzacy();
        x.setRokAkademicki(rok);
        x.setSemestr(semestr);
        x.setPrzedmioty(przedmiot);
        x.setProwadzacy(prowadzacy);
        return x;
    }

    private Oceny ocena(double wartosc, LocalDate data, int termin, String rodzaj, String uwagi,
                        Studenci student, PrzedmiotyProwadzacy pp) {
        Oceny o = new Oceny();
        o.setOcena(wartosc);
        o.setDataWystawienia(data);
        o.setTermin(termin);
        o.setRodzaj(rodzaj);
        o.setUwagi(uwagi);
        o.setStudenci(student);
        o.setPrzedmiotyProwadzacy(pp);
        return o;
    }
}