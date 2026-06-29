package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.exception.ResourceNotFoundException;
import polsl.filip.take.model.Przedmioty;
import polsl.filip.take.model.Studenci;
import polsl.filip.take.service.OcenyService;
import polsl.filip.take.service.PrzedmiotyService;
import polsl.filip.take.service.StudenciService;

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

    @GetMapping
    public CollectionModel<EntityModel<Studenci>> getAllStudenci() {

        List<EntityModel<Studenci>> list = studenciService.getAllStudenci()
                .stream()
                .map(s -> EntityModel.of(s,
                        linkTo(methodOn(StudenciController.class)
                                .getStudentById(s.getId())).withSelfRel()
                ))
                .toList();

        return CollectionModel.of(
                list,
                linkTo(methodOn(StudenciController.class)
                        .getAllStudenci()).withSelfRel()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Studenci>> getStudentById(@PathVariable Long id) {

        Studenci student = studenciService.getStudentById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Nie znaleziono studenta o ID: " + id)
                );

        EntityModel<Studenci> model = EntityModel.of(student);

        model.add(linkTo(methodOn(StudenciController.class)
                .getStudentById(id)).withSelfRel());

        model.add(linkTo(methodOn(StudenciController.class)
                .getAllStudenci()).withRel("all"));

        model.add(linkTo(methodOn(StudenciController.class)
                .getWarunkowi()).withRel("warunek"));

        model.add(linkTo(methodOn(StudenciController.class)
                .deleteStudent(id)).withRel("delete"));

        model.add(linkTo(methodOn(StudenciController.class)
                .updateStudent(id, null)).withRel("update"));

        model.add(linkTo(methodOn(StudenciController.class)
                .getSrednia(id)).withRel("srednia"));

        model.add(linkTo(methodOn(StudenciController.class)
                .getSredniaWazona(id)).withRel("sredniaWazona"));

        model.add(linkTo(methodOn(StudenciController.class)
                .getPrzedmioty(1, student.getKierunek().getId()))
                .withRel("przedmioty"));

        return ResponseEntity.ok(model);
    }

    @GetMapping("/grupa/{prowadzacyId}")
    public List<Studenci> getStudentsByProwadzacy(@PathVariable Long prowadzacyId) {
        return studenciService.getStudentsByProwadzacy(prowadzacyId);
    }

    @PostMapping
    public Studenci createStudent(@RequestBody Studenci student) {
        return studenciService.createStudent(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Studenci> updateStudent(
            @PathVariable Long id,
            @RequestBody Studenci studentDetails) {

        try {
            return ResponseEntity.ok(
                    studenciService.updateStudent(id, studentDetails)
            );
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException("Student nie istnieje: " + id);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studenciService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/warunek")
    public List<Studenci> getWarunkowi() {
        return studenciService.getWarunkowi();
    }

    @GetMapping("/{id}/srednia")
    public ResponseEntity<Double> getSrednia(@PathVariable Long id) {
        return ResponseEntity.ok(ocenyService.getSrednia(id));
    }

    @GetMapping("/przedmioty/{semestr}/{kierunekId}")
    public List<Przedmioty> getPrzedmioty(
            @PathVariable int semestr,
            @PathVariable Long kierunekId) {

        return przedmiotyService.findBySemestrAndKierunek(semestr, kierunekId);
    }

    @GetMapping("/{id}/srednia-wazona")
    public ResponseEntity<Double> getSredniaWazona(@PathVariable Long id) {
        return ResponseEntity.ok(ocenyService.getSredniaWazona(id));
    }
}