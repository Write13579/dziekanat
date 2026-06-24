package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Przedmioty;
import polsl.filip.take.model.Studenci;
import polsl.filip.take.service.OcenyService;
import polsl.filip.take.service.PrzedmiotyService;
import polsl.filip.take.service.StudenciService;

import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/studenci")
public class StudenciController {

    private final StudenciService studenciService;
    private final OcenyService ocenyService;
    private final PrzedmiotyService przedmiotyService;

    @Autowired
    public StudenciController(
            StudenciService studenciService,
            OcenyService ocenyService,
            PrzedmiotyService przedmiotyService) {

        this.studenciService = studenciService;
        this.ocenyService = ocenyService;
        this.przedmiotyService = przedmiotyService;
    }

    // =========================
    // READ - wszyscy studenci
    // =========================
    @GetMapping
    public List<Studenci> getAllStudenci() {
        return studenciService.getAllStudenci();
    }

    // =========================
    // READ - student po ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Studenci>> getStudentById(@PathVariable Long id) {
        return studenciService.getStudentById(id)
                .map(s -> {
                    EntityModel<Studenci> model = EntityModel.of(s);
                    model.add(linkTo(methodOn(StudenciController.class).getStudentById(id)).withSelfRel());
                    model.add(linkTo(methodOn(StudenciController.class).getAllStudenci()).withRel("all-students"));
                    if (s.getKierunek() != null) {
                        model.add(linkTo(methodOn(KierunekController.class)
                                .getKierunekById(s.getKierunek().getId())).withRel("kierunek"));
                    }
                    model.add(linkTo(methodOn(StudenciController.class).getSrednia(id)).withRel("srednia"));
                    return ResponseEntity.ok(model);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // READ - studenci prowadzącego
    // =========================
    @GetMapping("/grupa/{prowadzacyId}")
    public List<Studenci> getStudentsByProwadzacy(@PathVariable Long prowadzacyId) {
        return studenciService.getStudentsByProwadzacy(prowadzacyId);
    }

    // =========================
    // CREATE
    // =========================
    @PostMapping
    public Studenci createStudent(@RequestBody Studenci student) {
        return studenciService.createStudent(student);
    }

    // =========================
    // UPDATE
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<Studenci> updateStudent(
            @PathVariable Long id,
            @RequestBody Studenci studentDetails) {

        try {
            return ResponseEntity.ok(
                    studenciService.updateStudent(id, studentDetails)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studenciService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // =========================
    // WARUNEK
    // =========================
    @GetMapping("/warunek")
    public List<Studenci> getWarunkowi() {
        return studenciService.getWarunkowi();
    }

    // =========================
    // ŚREDNIA
    // =========================
    @GetMapping("/{id}/srednia")
    public double getSrednia(@PathVariable Long id) {
        return ocenyService.getSrednia(id);
    }

    // =========================
    // PRZEDMIOTY
    // =========================
    @GetMapping("/przedmioty/{semestr}/{kierunekId}")
    public List<Przedmioty> getPrzedmioty(
            @PathVariable int semestr,
            @PathVariable Long kierunekId) {

        return przedmiotyService.findBySemestrAndKierunek(semestr, kierunekId);
    }
    
    @GetMapping("/{id}/srednia-wazona")
    public double getSredniaWazona(@PathVariable Long id) {
        return ocenyService.getSredniaWazona(id);
    }
}