package polsl.filip.take.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Przedmioty;
import polsl.filip.take.service.PrzedmiotyService;

import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/przedmioty")
public class PrzedmiotyController {

    private final PrzedmiotyService service;

    public PrzedmiotyController(PrzedmiotyService service) {
        this.service = service;
    }

    // READ ALL
    @GetMapping
    public List<Przedmioty> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Przedmioty>> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(p -> {
                    EntityModel<Przedmioty> model = EntityModel.of(p);
                    model.add(linkTo(methodOn(PrzedmiotyController.class).getById(id)).withSelfRel());
                    model.add(linkTo(methodOn(PrzedmiotyController.class).getAll()).withRel("all-przedmioty"));

                    if (p.getKierunek() != null) {
                        model.add(linkTo(methodOn(KierunekController.class)
                                .getKierunekById(p.getKierunek().getId())).withRel("kierunek"));
                    }

                    return ResponseEntity.ok(model);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE
    @PostMapping
    public Przedmioty create(@RequestBody Przedmioty p) {
        return service.create(p);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Przedmioty> update(
            @PathVariable Long id,
            @RequestBody Przedmioty p) {
        try {
            return ResponseEntity.ok(service.update(id, p));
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
}