package polsl.filip.take.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import polsl.filip.take.model.Oceny;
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

    public Oceny create(Oceny ocena) {
        return ocenyRepository.save(ocena);
    }

    public Oceny update(Long id, Oceny updated) {
        Oceny ocena = getById(id);

        ocena.setOcena(updated.getOcena());
        ocena.setDataWystawienia(updated.getDataWystawienia());
        ocena.setTermin(updated.getTermin());
        ocena.setRodzaj(updated.getRodzaj());
        ocena.setUwagi(updated.getUwagi());
        ocena.setStudenci(updated.getStudenci());
        ocena.setPrzedmiotyProwadzacy(updated.getPrzedmiotyProwadzacy());

        return ocenyRepository.save(ocena);
    }

    public void delete(Long id) {
        ocenyRepository.deleteById(id);
    }
}