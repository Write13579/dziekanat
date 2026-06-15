package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Studenci;
import polsl.filip.take.service.StudenciService;

@RestController
@RequestMapping("/api/studenci")
public class StudenciController {

    private final StudenciService studenciService;

    @Autowired
    public StudenciController(StudenciService studenciService) {
        this.studenciService = studenciService;
    }

    // =========================
    // READ - wszyscy studenci (dziekanat)
    // =========================
    @GetMapping
    public List<Studenci> getAllStudenci() {
        return studenciService.getAllStudenci();
    }

    // =========================
    // READ - student po ID (konto / podgląd własny)
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Studenci> getStudentById(@PathVariable Long id) {
        return studenciService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // READ - prowadzący widzi studentów swojej grupy
    // =========================
    @GetMapping("/grupa/{prowadzacyId}")
    public List<Studenci> getStudentsByProwadzacy(@PathVariable Long prowadzacyId) {
        return studenciService.getStudentsByProwadzacy(prowadzacyId);
    }

    // =========================
    // CREATE - dodanie studenta
    // =========================
    @PostMapping
    public Studenci createStudent(@RequestBody Studenci student) {
        return studenciService.createStudent(student);
    }

    // =========================
    // UPDATE - zmiana danych (adres, telefon itd.)
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<Studenci> updateStudent(
            @PathVariable Long id,
            @RequestBody Studenci studentDetails) {

        try {
            Studenci updatedStudent =
                    studenciService.updateStudent(id, studentDetails);

            return ResponseEntity.ok(updatedStudent);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // =========================
    // DELETE - usunięcie studenta
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studenciService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}