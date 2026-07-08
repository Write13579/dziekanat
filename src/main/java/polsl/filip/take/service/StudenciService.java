package polsl.filip.take.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import polsl.filip.take.model.Studenci;
import polsl.filip.take.repository.StudenciRepository;

@Service
public class StudenciService {

    private final StudenciRepository studenciRepository;

    // Wstrzykiwanie zależności przez konstruktor - najlepsza praktyka
    @Autowired
    public StudenciService(StudenciRepository studenciRepository) {
        this.studenciRepository = studenciRepository;
    }

    // Metoda do pobierania wszystkich studentów
    public List<Studenci> getAllStudenci() {
        return studenciRepository.findAll();
    }

    // Metoda do pobierania studenta po ID
    public Optional<Studenci> getStudentById(Long id) {
        return studenciRepository.findById(id);
    }

    // Metoda do dodawania nowego studenta
    public Studenci createStudent(Studenci student) {
    	// Sprawdzenie czy numer albumu już istnieje
        Optional<Studenci> existingStudent = studenciRepository
                .findByNrAlbumu(student.getNrAlbumu());

        if (existingStudent.isPresent()) {
            throw new RuntimeException(
                    "Student o numerze albumu "
                    + student.getNrAlbumu()
                    + " już istnieje!");
        }

        // Sprawdzenie czy PESEL już istnieje
        Optional<Studenci> existingPesel = studenciRepository
                .findByPesel(student.getPesel());

        if (existingPesel.isPresent() && existingPesel != null) {
            throw new RuntimeException(
                    "Student o numerze PESEL "
                    + student.getPesel()
                    + " już istnieje!");
        }

        // Sprawdzenie czy email już istnieje
        Optional<Studenci> existingEmail = studenciRepository
                .findByEmail(student.getEmail());

        if (existingEmail.isPresent() && existingEmail != null) {
            throw new RuntimeException(
                    "Student o emailu "
                    + student.getEmail()
                    + " już istnieje!");
        }
        
        if (!isValidPesel(student.getPesel())) {
            throw new RuntimeException("Niepoprawny format PESEL");
        }
        
        return studenciRepository.save(student);
    }
    
    // Metoda do aktualizacji studenta
    public Studenci updateStudent(Long id, Studenci studentDetails) {
        Studenci student = studenciRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono studenta o ID: " + id));
        
        if (studentDetails.getImie() != null) student.setImie(studentDetails.getImie());
        if (studentDetails.getNazwisko() != null) student.setNazwisko(studentDetails.getNazwisko());
        if (studentDetails.getTelefon() != null) student.setTelefon(studentDetails.getTelefon());
        if (studentDetails.getAdres() != null) student.setAdres(studentDetails.getAdres());
        if (studentDetails.getRokStudiow() > 0) student.setRokStudiow(studentDetails.getRokStudiow());
        if (studentDetails.getStatus() != null) student.setStatus(studentDetails.getStatus());
        if (studentDetails.getDataUrodzenia() != null) student.setDataUrodzenia(studentDetails.getDataUrodzenia());
        if (studentDetails.getDataImmatrykulacji() != null) student.setDataImmatrykulacji(studentDetails.getDataImmatrykulacji());
        if (studentDetails.getKierunek() != null) student.setKierunek(studentDetails.getKierunek());
        
        return studenciRepository.save(student);
    }

    // Metoda do usuwania studenta
    public void deleteStudent(Long id) {
        studenciRepository.deleteById(id);
    }
    
    // Prowadzący widzi studentów swojej grupy
    public List<Studenci> getStudentsByProwadzacy(Long prowadzacyId) {
        return studenciRepository.findStudentsByProwadzacy(prowadzacyId);
    }

    public List<Studenci> getFailingByPrzedmiotProwadzacy(Long ppId) {
        return studenciRepository.findFailingByPrzedmiotProwadzacy(ppId);
    }

    public List<Studenci> getStudenciByKierunekId(Long kierunekId) {
        return studenciRepository.findByKierunek_Id(kierunekId);
    }
    
    public List<Studenci> getWarunkowi() {
        return studenciRepository.findByStatusIgnoreCase("warunek");
    }
    
    private boolean isValidPesel(String pesel) {
        if (pesel == null || !pesel.matches("\\d{11}")) 
        	return false;
        return true;
    }
}