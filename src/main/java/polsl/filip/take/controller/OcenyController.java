package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Oceny;
import polsl.filip.take.service.OcenyService;

import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/oceny")
public class OcenyController {

    private final OcenyService ocenyService;

    @Autowired
    public OcenyController(OcenyService ocenyService) {
        this.ocenyService = ocenyService;
    }

    // GET all
    @GetMapping
    public List<Oceny> getAll() {
        return ocenyService.getAll();
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Oceny>> getById(@PathVariable Long id) {
        try {
            Oceny o = ocenyService.getById(id);

            EntityModel<Oceny> model = EntityModel.of(o);
            model.add(linkTo(methodOn(OcenyController.class).getById(id)).withSelfRel());
            model.add(linkTo(methodOn(OcenyController.class).getAll()).withRel("all-oceny"));

            if (o.getStudenci() != null) {
                model.add(linkTo(methodOn(StudenciController.class)
                        .getStudentById(o.getStudenci().getId())).withRel("student"));
            }
            if (o.getPrzedmiotyProwadzacy() != null) {
                Long ppId = o.getPrzedmiotyProwadzacy().getId();
                model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                        .getById(ppId)).withRel("przedmiot-prowadzacy"));
                model.add(linkTo(methodOn(OcenyController.class)
                        .getFailingByPrzedmiotProwadzacy(ppId)).withRel("niezaliczone-dla-pp"));
            }

            return ResponseEntity.ok(model);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // CREATE
    @PostMapping
    public Oceny create(@RequestBody Oceny ocena) {
        return ocenyService.create(ocena);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Oceny> update(@PathVariable Long id, @RequestBody Oceny ocena) {
        try {
            return ResponseEntity.ok(ocenyService.update(id, ocena));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ocenyService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
 // GET: studenci/oceny niezaliczone dla danego przypisania przedmiot-prowadzacy
    @GetMapping("/niezaliczone/{ppId}")
    public List<Oceny> getFailingByPrzedmiotProwadzacy(@PathVariable Long ppId) {
        return ocenyService.getFailingByPrzedmiotyProwadzacy(ppId);
    }
}