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

import polsl.filip.take.model.Studenci;
import polsl.filip.take.service.StudenciService;

@RestController
@RequestMapping("/api/studenci") // Wszystkie endpointy w tej klasie będą zaczynać się od /api/studenci
public class StudenciController {

    private final StudenciService studenciService;

    @Autowired
    public StudenciController(StudenciService studenciService) {
        this.studenciService = studenciService;
    }

    // GET /api/studenci - pobierz wszystkich studentów
    @GetMapping
    public List<Studenci> getAllStudenci() {
        return studenciService.getAllStudenci();
    }

    // GET /api/studenci/{id} - pobierz studenta o konkretnym ID
    @GetMapping("/{id}")
    public ResponseEntity<Studenci> getStudentById(@PathVariable Long id) {
        return studenciService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // GET /api/studenci/grupa/{id?}
    // XXX
    
    // POST /api/studenci - stwórz nowego studenta
    @PostMapping
    public Studenci createStudent(@RequestBody Studenci student) {
        return studenciService.createStudent(student);
    }
    
    // PUT /api/studenci/{id} - zaktualizuj studenta o konkretnym ID
    @PutMapping("/{id}")
    public ResponseEntity<Studenci> updateStudent(@PathVariable Long id, @RequestBody Studenci studentDetails) {
        try {
            Studenci updatedStudent = studenciService.updateStudent(id, studentDetails);
            return ResponseEntity.ok(updatedStudent);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/studenci/{id} - usuń studenta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studenciService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}