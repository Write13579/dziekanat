package polsl.filip.take.controller;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.exception.ResourceNotFoundException;
import polsl.filip.take.model.PrzedmiotyProwadzacy;
import polsl.filip.take.service.PrzedmiotyProwadzacyService;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/przedmioty-prowadzacy")
public class PrzedmiotyProwadzacyController {

    private final PrzedmiotyProwadzacyService service;

    public PrzedmiotyProwadzacyController(PrzedmiotyProwadzacyService service) {
        this.service = service;
    }

    // READ ALL
    @GetMapping
    public CollectionModel<EntityModel<PrzedmiotyProwadzacy>> getAll() {

        List<EntityModel<PrzedmiotyProwadzacy>> list = service.getAll()
                .stream()
                .map(pp -> EntityModel.of(pp,
                        linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                                .getById(pp.getId())).withSelfRel()
                ))
                .toList();

        return CollectionModel.of(
                list,
                linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                        .getAll()).withSelfRel()
        );
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<PrzedmiotyProwadzacy>> getById(@PathVariable Long id) {

        return service.getById(id)
                .map(pp -> {

                    EntityModel<PrzedmiotyProwadzacy> model = EntityModel.of(pp);

                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                            .getById(id)).withSelfRel());

                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                            .getAll()).withRel("all"));

                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                            .delete(id)).withRel("delete"));

                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                            .update(id, null)).withRel("update"));

                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                            .getByProwadzacyAndRok(
                                    pp.getProwadzacy().getId(),
                                    ""
                            )).withRel("filter"));

                    return ResponseEntity.ok(model);
                })
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "nie znaleziono relacji Przedmioty-Prowadzacy o ID: " + id
                        )
                );
    }

    // CREATE
    @PostMapping
    public PrzedmiotyProwadzacy create(@RequestBody PrzedmiotyProwadzacy pp) {
        return service.create(pp);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<PrzedmiotyProwadzacy> update(
            @PathVariable Long id,
            @RequestBody PrzedmiotyProwadzacy pp) {

        try {
            return ResponseEntity.ok(service.update(id, pp));
        } catch (RuntimeException e) {
            throw new ResourceNotFoundException(
                    "nie znaleziono PrzedmiotyProwadzacy o ID: " + id
            );
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // FILTER
    @GetMapping("/prowadzacy/{prowadzacyId}/rok/{rok}")
    public List<PrzedmiotyProwadzacy> getByProwadzacyAndRok(
            @PathVariable Long prowadzacyId,
            @PathVariable String rok) {
        return service.getByProwadzacyAndRok(prowadzacyId, rok);
    }
}