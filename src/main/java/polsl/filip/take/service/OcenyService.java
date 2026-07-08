package polsl.filip.take.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import polsl.filip.take.model.Oceny;
import polsl.filip.take.model.Studenci;
import polsl.filip.take.repository.OcenyRepository;
import polsl.filip.take.repository.StudenciRepository;

@Service
public class OcenyService {

    private final OcenyRepository ocenyRepository;
    private final StudenciRepository studenciRepository;

    @Autowired
    public OcenyService(
            OcenyRepository ocenyRepository, 
            StudenciRepository studenciRepository) {
        this.ocenyRepository = ocenyRepository;
        this.studenciRepository = studenciRepository;
    }

    public List<Oceny> getAll() {
        return ocenyRepository.findAll();
    }

    public Oceny getById(Long id) {
        return ocenyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono oceny o ID: " + id));
    }

    private void checkWarunek(Long studentId, Long ppId) {
        long ndst = ocenyRepository.countFailingGradesByStudentAndPrzedmiotProwadzacy(studentId, ppId);

        if (ndst >= 3) {
            Studenci s = studenciRepository.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Nie znaleziono studenta o ID: " + studentId));
            s.setStatus("warunek");
            studenciRepository.save(s);
        }
    }

    public Oceny create(Oceny ocena) {
        if (ocena.getDataWystawienia() == null) {
            ocena.setDataWystawienia(LocalDate.now());
        }
        Oceny saved = ocenyRepository.save(ocena);

        checkWarunek(
                saved.getStudenci().getId(),
                saved.getPrzedmiotyProwadzacy().getId()
        );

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

        Oceny saved = ocenyRepository.save(ocena);

        checkWarunek(
            saved.getStudenci().getId(),
            saved.getPrzedmiotyProwadzacy().getId()
        );
        
        return saved;
    }

    public void delete(Long id) {
        ocenyRepository.deleteById(id);
    }

    public double getSrednia(Long studentId) {
        List<Oceny> oceny = ocenyRepository.findByStudenciId(studentId);
        return oceny.stream().mapToDouble(Oceny::getOcena).average().orElse(0.0);
    }

    public double getSredniaWazona(Long studentId) {
        List<Oceny> oceny = ocenyRepository.findByStudenciId(studentId);

        double licznik = oceny.stream()
                .filter(o -> o.getPrzedmiotyProwadzacy() != null
                        && o.getPrzedmiotyProwadzacy().getPrzedmioty() != null)
                .mapToDouble(o -> o.getOcena() * o.getPrzedmiotyProwadzacy().getPrzedmioty().getEcts())
                .sum();

        int mianownik = oceny.stream()
                .filter(o -> o.getPrzedmiotyProwadzacy() != null
                        && o.getPrzedmiotyProwadzacy().getPrzedmioty() != null)
                .mapToInt(o -> o.getPrzedmiotyProwadzacy().getPrzedmioty().getEcts())
                .sum();

        if (mianownik == 0) return 0.0;
        return Math.round((licznik / mianownik) * 100.0) / 100.0;
    }

    public List<Oceny> getFailingByPrzedmiotyProwadzacy(Long ppId) {
        return ocenyRepository.findFailingOcenyByPrzedmiotyProwadzacyId(ppId);
    }

    public List<Oceny> getOcenyByStudentId(Long studentId) {
        return ocenyRepository.findByStudenciId(studentId);
    }

    public List<Oceny> getOcenyByPrzedmiotyProwadzacyId(Long ppId) {
        return ocenyRepository.findByPrzedmiotyProwadzacy_Id(ppId);
    }
}