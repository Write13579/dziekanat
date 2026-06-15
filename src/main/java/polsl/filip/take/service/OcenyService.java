package polsl.filip.take.service;

import java.util.List;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import polsl.filip.take.model.Oceny;
import polsl.filip.take.model.Studenci;
import polsl.filip.take.repository.OcenyRepository;

@Service
public class OcenyService {

    private final OcenyRepository ocenyRepository;

    @Autowired
    public OcenyService(OcenyRepository ocenyRepository) {
        this.ocenyRepository = ocenyRepository;
    }

    public List<Oceny> getAll() {
        return ocenyRepository.findAll();
    }

    public Oceny getById(Long id) {
        return ocenyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono oceny o ID: " + id));
    }
    
    private void checkWarunek(Long studentId) {

        List<Oceny> oceny = ocenyRepository.findByStudenciId(studentId);

        long ndst = oceny.stream()
                .filter(o -> o.getOcena() <= 2.0)
                .count();

        if (ndst >= 3) {
            Studenci s = oceny.get(0).getStudenci();
            s.setStatus("warunek");
        }
    }

    public Oceny create(Oceny ocena) {

        Oceny saved = ocenyRepository.save(ocena);

        checkWarunek(ocena.getStudenci().getId());

        return saved;
    }
    
    public Oceny update(Long id, Oceny updated) {
        Oceny ocena = getById(id);

        long dni = ChronoUnit.DAYS.between(ocena.getDataWystawienia(), LocalDate.now());

        if (dni > 14) {
            throw new RuntimeException("Nie można edytować oceny po 14 dniach");
        }

        ocena.setOcena(updated.getOcena());
        ocena.setDataWystawienia(updated.getDataWystawienia());
        ocena.setTermin(updated.getTermin());
        ocena.setRodzaj(updated.getRodzaj());
        ocena.setUwagi(updated.getUwagi());

        return ocenyRepository.save(ocena);
    }

    public void delete(Long id) {
        ocenyRepository.deleteById(id);
    }
    
    public double getSrednia(Long studentId) {

        List<Oceny> oceny = ocenyRepository.findByStudenciId(studentId);

        return oceny.stream()
                .mapToDouble(Oceny::getOcena)
                .average()
                .orElse(0.0);
    }
}