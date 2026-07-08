package polsl.filip.take.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import polsl.filip.take.model.Kierunek;
import polsl.filip.take.repository.KierunekRepository;

@Service
public class KierunekService {

    private final KierunekRepository kierunekRepository;

    @Autowired
    public KierunekService(KierunekRepository kierunekRepository) {
        this.kierunekRepository = kierunekRepository;
    }

    // Pobierz wszystkie kierunki
    public List<Kierunek> getAllKierunki() {
        return kierunekRepository.findByDeletedAtIsNull();
    }

    // Pobierz kierunek po ID
    public Optional<Kierunek> getKierunekById(Long id) {
        return kierunekRepository.findById(id)
                .filter(kierunek -> kierunek.getDeletedAt() == null);
    }

    // Dodaj nowy kierunek
    public Kierunek createKierunek(Kierunek kierunek) {
        return kierunekRepository.save(kierunek);
    }

    // Aktualizacja kierunku
    public Kierunek updateKierunek(Long id, Kierunek kierunekDetails) {

        Kierunek kierunek = kierunekRepository.findById(id)
                .filter(existing -> existing.getDeletedAt() == null)
                .orElseThrow(() -> new RuntimeException("Kierunek nie istnieje"));

        kierunek.setNazwa(kierunekDetails.getNazwa());
        kierunek.setWydzial(kierunekDetails.getWydzial());
        kierunek.setStopien(kierunekDetails.getStopien());
        kierunek.setTryb(kierunekDetails.getTryb());
        kierunek.setLiczbaSemestrow(kierunekDetails.getLiczbaSemestrow());

        return kierunekRepository.save(kierunek);
    }

    // Usuń kierunek
    public void deleteKierunek(Long id) {
        Kierunek k = kierunekRepository.findById(id)
                .filter(existing -> existing.getDeletedAt() == null)
                .orElseThrow(() -> new RuntimeException("Kierunek nie istnieje"));
        k.setDeletedAt(LocalDateTime.now());
        kierunekRepository.save(k);
    }
}