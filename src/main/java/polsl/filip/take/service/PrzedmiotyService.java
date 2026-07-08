package polsl.filip.take.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import polsl.filip.take.model.Przedmioty;
import polsl.filip.take.repository.PrzedmiotyRepository;

@Service
public class PrzedmiotyService {

    private final PrzedmiotyRepository repository;

    public PrzedmiotyService(PrzedmiotyRepository repository) {
        this.repository = repository;
    }

    public List<Przedmioty> getAll() {
        return repository.findByDeletedAtIsNull();
    }

    public Optional<Przedmioty> getById(Long id) {
        return repository.findById(id)
                .filter(przedmiot -> przedmiot.getDeletedAt() == null);
    }

    public Przedmioty create(Przedmioty p) {
        return repository.save(p);
    }

    public Przedmioty update(Long id, Przedmioty details) {
        Przedmioty p = repository.findById(id)
                .filter(existing -> existing.getDeletedAt() == null)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono przedmiotu"));

        if (details.getKodPrzedmiotu() != null)
            p.setKodPrzedmiotu(details.getKodPrzedmiotu());

        if (details.getNazwa() != null)
            p.setNazwa(details.getNazwa());

        if (details.getEcts() != 0)
            p.setEcts(details.getEcts());

        if (details.getForma() != null)
            p.setForma(details.getForma());

        if (details.getLiczbaGodzin() != 0)
            p.setLiczbaGodzin(details.getLiczbaGodzin());

        if (details.getSemestr() != 0)
            p.setSemestr(details.getSemestr());

        if (details.getKierunek() != null)
            p.setKierunek(details.getKierunek());

        return repository.save(p);
    }

    public void delete(Long id) {
        Przedmioty p = repository.findById(id)
                .filter(existing -> existing.getDeletedAt() == null)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono przedmiotu"));
        p.setDeletedAt(LocalDateTime.now());
        repository.save(p);
    }

    public List<Przedmioty> getPrzedmiotyByKierunekId(Long kierunekId) {
        return repository.findByKierunek_IdAndDeletedAtIsNull(kierunekId);
    }

    public List<Przedmioty> findBySemestrAndKierunek(int semestr, Long kierunekId) {
        return repository.findBySemestrAndKierunek(semestr, kierunekId);
    }
}