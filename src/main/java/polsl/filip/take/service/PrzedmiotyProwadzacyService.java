package polsl.filip.take.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import polsl.filip.take.model.PrzedmiotyProwadzacy;
import polsl.filip.take.repository.PrzedmiotyProwadzacyRepository;

@Service
public class PrzedmiotyProwadzacyService {

    private final PrzedmiotyProwadzacyRepository repository;

    public PrzedmiotyProwadzacyService(PrzedmiotyProwadzacyRepository repository) {
        this.repository = repository;
    }

    public List<PrzedmiotyProwadzacy> getAll() {
        return repository.findAll();
    }

    public Optional<PrzedmiotyProwadzacy> getById(Long id) {
        return repository.findById(id);
    }

    public PrzedmiotyProwadzacy create(PrzedmiotyProwadzacy pp) {
        return repository.save(pp);
    }

    public PrzedmiotyProwadzacy update(Long id, PrzedmiotyProwadzacy details) {
        PrzedmiotyProwadzacy pp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono przypisania"));

        if (details.getRokAkademicki() != null)
            pp.setRokAkademicki(details.getRokAkademicki());

        if (details.getSemestr() != null)
            pp.setSemestr(details.getSemestr());

        if (details.getPrzedmioty() != null)
            pp.setPrzedmioty(details.getPrzedmioty());

        if (details.getProwadzacy() != null)
            pp.setProwadzacy(details.getProwadzacy());

        return repository.save(pp);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    public List<PrzedmiotyProwadzacy> getByProwadzacyAndRok(Long prowadzacyId, String rok) {
        return repository.findByProwadzacyAndRok(prowadzacyId, rok);
    }

    public List<PrzedmiotyProwadzacy> getByProwadzacyId(Long prowadzacyId) {
        return repository.findByProwadzacy_Id(prowadzacyId);
    }

    public List<PrzedmiotyProwadzacy> getByPrzedmiotId(Long przedmiotId) {
        return repository.findByPrzedmioty_Id(przedmiotId);
    }
}