package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.exception.ResourceNotFoundException;
import polsl.filip.take.model.Oceny;
import polsl.filip.take.service.OcenyService;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/oceny")
public class OcenyController {

    private final OcenyService ocenyService;

    @Autowired
    public OcenyController(OcenyService ocenyService) {
        this.ocenyService = ocenyService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Oceny>>> getAll() {

        List<EntityModel<Oceny>> list = ocenyService.getAll()
                .stream()
                .map(o -> EntityModel.of(o,
                        linkTo(methodOn(OcenyController.class)
                                .getById(o.getId())).withSelfRel()
                ))
                .toList();

        return ResponseEntity.ok(
                CollectionModel.of(
                        list,
                        linkTo(methodOn(OcenyController.class)
                                .getAll()).withSelfRel()
                )
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Oceny>> getById(@PathVariable Long id) {

        try {
            Oceny ocena = ocenyService.getById(id);

            EntityModel<Oceny> model = EntityModel.of(ocena);

            model.add(linkTo(methodOn(OcenyController.class)
                    .getById(id)).withSelfRel());

            model.add(linkTo(methodOn(OcenyController.class)
                    .getAll()).withRel("all"));

            model.add(linkTo(methodOn(OcenyController.class)
                    .delete(id)).withRel("delete"));

            model.add(linkTo(OcenyController.class)
                    .slash(id)
                    .withRel("update"));

            return ResponseEntity.ok(model);

        } catch (RuntimeException ex) {
            throw new ResourceNotFoundException(ex.getMessage());
        }
    }

    // CREATE
    @PostMapping
    public Oceny create(@RequestBody Oceny ocena) {
        return ocenyService.create(ocena);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Oceny> update(
            @PathVariable Long id,
            @RequestBody Oceny ocena) {

        Oceny updated = ocenyService.update(id, ocena);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ocenyService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // NIEZALICZONE
    @GetMapping("/niezaliczone/{ppId}")
    public List<Oceny> getFailingByPrzedmiotProwadzacy(@PathVariable Long ppId) {
        return ocenyService.getFailingByPrzedmiotyProwadzacy(ppId);
    }
}