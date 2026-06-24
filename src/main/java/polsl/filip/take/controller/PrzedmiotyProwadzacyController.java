package polsl.filip.take.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.PrzedmiotyProwadzacy;
import polsl.filip.take.service.PrzedmiotyProwadzacyService;

import org.springframework.hateoas.EntityModel;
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
    public List<PrzedmiotyProwadzacy> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<PrzedmiotyProwadzacy>> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(pp -> {
                    EntityModel<PrzedmiotyProwadzacy> model = EntityModel.of(pp);
                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class).getById(id)).withSelfRel());
                    model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class).getAll()).withRel("all-przypisania"));

                    if (pp.getPrzedmioty() != null) {
                        model.add(linkTo(methodOn(PrzedmiotyController.class)
                                .getById(pp.getPrzedmioty().getId())).withRel("przedmiot"));
                    }
                    if (pp.getProwadzacy() != null) {
                        model.add(linkTo(methodOn(ProwadzacyController.class)
                                .getById(pp.getProwadzacy().getId())).withRel("prowadzacy"));
                        model.add(linkTo(methodOn(PrzedmiotyProwadzacyController.class)
                                .getByProwadzacyAndRok(pp.getProwadzacy().getId(), pp.getRokAkademicki()))
                                .withRel("inne-przedmioty-prowadzacego-w-roku"));
                    }

                    return ResponseEntity.ok(model);
                })
                .orElse(ResponseEntity.notFound().build());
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
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/prowadzacy/{prowadzacyId}/rok/{rok}")
    public List<PrzedmiotyProwadzacy> getByProwadzacyAndRok(
            @PathVariable Long prowadzacyId,
            @PathVariable String rok) {
        return service.getByProwadzacyAndRok(prowadzacyId, rok);
    }
}