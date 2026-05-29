package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import polsl.filip.take.model.Prowadzacy;
import polsl.filip.take.model.Studenci;
import polsl.filip.take.service.ProwadzacyService;
import polsl.filip.take.service.StudenciService;

@RestController
@RequestMapping("/api/prowadzacy") // Wszystkie endpointy w tej klasie będą zaczynać się od /api/studenci
public class ProwadzacyController {

    private final ProwadzacyService prowadzacyService;

    @Autowired
    public ProwadzacyController(ProwadzacyService prowadzacyService) {
        this.prowadzacyService = prowadzacyService;
    }

    // GET /api/prowadzacy - pobierz wszystkich prowadzacych
    @GetMapping
    public List<Prowadzacy> getAllProwadzacy() {
        return prowadzacyService.getAllProwadzacy();
    }

    // GET /api/prowadzacy/{id} - pobierz dane kontaktowe prowadzacego
    @GetMapping("/{id}")
    public ResponseEntity<Prowadzacy> getProwadzacyById(@PathVariable Long id) {
        return prowadzacyService.getProwadzacyById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    
    // POST /api/prowadzacy - stwórz nowego prowadzacego
    @PostMapping
    public Prowadzacy createProwadzacy(@RequestBody Prowadzacy prowadzacy) {
        return prowadzacyService.createProwadzacy(prowadzacy);
    }
//    
//    // PUT /api/studenci/{id} - zaktualizuj studenta o konkretnym ID
//    @PutMapping("/{id}")
//    public ResponseEntity<Studenci> updateStudent(@PathVariable Long id, @RequestBody Studenci studentDetails) {
//        try {
//            Studenci updatedStudent = studenciService.updateStudent(id, studentDetails);
//            return ResponseEntity.ok(updatedStudent);
//        } catch (RuntimeException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    // DELETE /api/studenci/{id} - usuń studenta
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
//        studenciService.deleteStudent(id);
//        return ResponseEntity.noContent().build();
//    }
}