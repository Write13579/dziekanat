package polsl.filip.take.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import polsl.filip.take.model.Prowadzacy;
import polsl.filip.take.repository.ProwadzacyRepository;

@Service
public class ProwadzacyService {

    private final ProwadzacyRepository prowadzacyRepository;

    // Wstrzykiwanie zależności przez konstruktor - najlepsza praktyka
    @Autowired
    public ProwadzacyService(ProwadzacyRepository prowadzacyRepository) {
        this.prowadzacyRepository = prowadzacyRepository;
    }

    // Metoda do pobierania wszystkich studentów
    public List<Prowadzacy> getAllProwadzacy() {
        return prowadzacyRepository.findAll();
    }

    // Metoda do pobierania studenta po ID
    public Optional<Prowadzacy> getProwadzacyById(Long id) {
        return prowadzacyRepository.findById(id);
    }

    // Metoda do dodawania nowego studenta
    public Prowadzacy createProwadzacy(Prowadzacy prowadzacy) {

        // Sprawdzenie czy email już istnieje
        Optional<Prowadzacy> existingEmail = prowadzacyRepository
                .findByEmail(prowadzacy.getEmail());

        if (existingEmail.isPresent() && existingEmail != null) {
            throw new RuntimeException(
                    "Prowadzacy o emailu "
                    + prowadzacy.getEmail()
                    + " już istnieje!");
        }
        return prowadzacyRepository.save(prowadzacy);
    }
//    
//    // Metoda do aktualizacji studenta
//    public Studenci updateStudent(Long id, Studenci studentDetails) {
//        Studenci student = studenciRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Nie znaleziono studenta o ID: " + id));
//        
////        student.setNrAlbumu(studentDetails.getNrAlbumu());
////        student.setImie(studentDetails.getImie());
////        student.setNazwisko(studentDetails.getNazwisko());
////        student.setPesel(studentDetails.getPesel());
////        student.setEmail(studentDetails.getEmail());
//        student.setTelefon(studentDetails.getTelefon());
////        student.setDataUrodzenia(studentDetails.getDataUrodzenia());
//        student.setAdres(studentDetails.getAdres());
////        student.setRokStudiow(studentDetails.getRokStudiow());
////        student.setStatus(studentDetails.getStatus());
////        student.setDataImmatrykulacji(studentDetails.getDataImmatrykulacji());
//        
//        return studenciRepository.save(student);
//    }
//
//    // Metoda do usuwania studenta
//    public void deleteStudent(Long id) {
//        studenciRepository.deleteById(id);
//    }
}