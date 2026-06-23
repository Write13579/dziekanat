package polsl.filip.take.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import polsl.filip.take.model.Prowadzacy;
import polsl.filip.take.repository.ProwadzacyRepository;

@Service
public class ProwadzacyService {

    private final ProwadzacyRepository repository;

    public ProwadzacyService(ProwadzacyRepository repository) {
        this.repository = repository;
    }

    public List<Prowadzacy> getAll() {
        return repository.findAll();
    }

    public Optional<Prowadzacy> getById(Long id) {
        return repository.findById(id);
    }

    public Prowadzacy create(Prowadzacy p) {
        return repository.save(p);
    }

    public Prowadzacy update(Long id, Prowadzacy details) {
        Prowadzacy p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono prowadzącego"));

        if (details.getTelefon() != null)
            p.setTelefon(details.getTelefon());

        if (details.getEmail() != null)
            p.setEmail(details.getEmail());

        if (details.getImie() != null)
            p.setImie(details.getImie());

        if (details.getNazwisko() != null)
            p.setNazwisko(details.getNazwisko());

        if (details.getTytulNaukowy() != null)
            p.setTytulNaukowy(details.getTytulNaukowy());

        if (details.getKatedra() != null)
            p.setKatedra(details.getKatedra());

        return repository.save(p);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    public List<Prowadzacy> getByKatedraAndTytul(String katedra, String tytul) {
        return repository.findByKatedraAndTytul(katedra, tytul);
    }
}