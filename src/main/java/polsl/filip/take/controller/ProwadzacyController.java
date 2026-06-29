package polsl.filip.take.controller;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.exception.ResourceNotFoundException;
import polsl.filip.take.model.Prowadzacy;
import polsl.filip.take.service.ProwadzacyService;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/prowadzacy")
public class ProwadzacyController {

    private final ProwadzacyService service;

    public ProwadzacyController(ProwadzacyService service) {
        this.service = service;
    }

    // READ ALL
    @GetMapping
    public CollectionModel<EntityModel<Prowadzacy>> getAll() {

        List<EntityModel<Prowadzacy>> list = service.getAll()
                .stream()
                .map(p -> EntityModel.of(p,
                        linkTo(methodOn(ProwadzacyController.class)
                                .getById(p.getId())).withSelfRel()
                ))
                .toList();

        return CollectionModel.of(
                list,
                linkTo(methodOn(ProwadzacyController.class)
                        .getAll()).withSelfRel()
        );
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Prowadzacy>> getById(@PathVariable Long id) {

        return service.getById(id)
                .map(p -> {

                    EntityModel<Prowadzacy> model = EntityModel.of(p);

                    model.add(linkTo(methodOn(ProwadzacyController.class)
                            .getById(id)).withSelfRel());

                    model.add(linkTo(methodOn(ProwadzacyController.class)
                            .getAll()).withRel("all"));

                    model.add(linkTo(methodOn(ProwadzacyController.class)
                            .delete(id)).withRel("delete"));

                    model.add(linkTo(methodOn(ProwadzacyController.class)
                            .update(id, null)).withRel("update"));

                    model.add(linkTo(methodOn(ProwadzacyController.class)
                            .getByKatedraAndTytul("", ""))
                            .withRel("filter"));

                    return ResponseEntity.ok(model);
                })
                .orElseThrow(() ->
                        new ResourceNotFoundException("Nie znaleziono prowadazacego o ID: " + id)
                );
    }

    // CREATE
    @PostMapping
    public Prowadzacy create(@RequestBody Prowadzacy p) {
        return service.create(p);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Prowadzacy> update(
            @PathVariable Long id,
            @RequestBody Prowadzacy p) {

        try {
            return ResponseEntity.ok(service.update(id, p));
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException(e.getMessage());
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // FILTER
    @GetMapping("/filtr")
    public List<Prowadzacy> getByKatedraAndTytul(
            @RequestParam String katedra,
            @RequestParam String tytul) {
        return service.getByKatedraAndTytul(katedra, tytul);
    }
}