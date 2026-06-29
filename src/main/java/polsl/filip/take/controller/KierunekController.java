package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.exception.ResourceNotFoundException;
import polsl.filip.take.model.Kierunek;
import polsl.filip.take.service.KierunekService;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/kierunki")
public class KierunekController {

    private final KierunekService kierunekService;

    @Autowired
    public KierunekController(KierunekService kierunekService) {
        this.kierunekService = kierunekService;
    }

    // GET ALL
    @GetMapping
    public CollectionModel<EntityModel<Kierunek>> getAllKierunki() {

        List<EntityModel<Kierunek>> list = kierunekService.getAllKierunki()
                .stream()
                .map(k -> EntityModel.of(k,
                        linkTo(methodOn(KierunekController.class)
                                .getKierunekById(k.getId())).withSelfRel()
                ))
                .toList();

        return CollectionModel.of(
                list,
                linkTo(methodOn(KierunekController.class)
                        .getAllKierunki()).withSelfRel()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Kierunek>> getKierunekById(@PathVariable Long id) {

        Kierunek k = kierunekService.getKierunekById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Kierunek nie istnieje: " + id)
                );

        EntityModel<Kierunek> model = EntityModel.of(k);

        model.add(linkTo(methodOn(KierunekController.class)
                .getKierunekById(id)).withSelfRel());

        model.add(linkTo(methodOn(KierunekController.class)
                .getAllKierunki()).withRel("all"));

        model.add(linkTo(methodOn(KierunekController.class)
                .deleteKierunek(id)).withRel("delete"));

        model.add(linkTo(methodOn(KierunekController.class)
                .updateKierunek(id, null)).withRel("update"));

        return ResponseEntity.ok(model);
    }

    // CREATE
    @PostMapping
    public Kierunek createKierunek(@RequestBody Kierunek kierunek) {
        return kierunekService.createKierunek(kierunek);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Kierunek> updateKierunek(
            @PathVariable Long id,
            @RequestBody Kierunek kierunekDetails) {

        Kierunek updated = kierunekService.updateKierunek(id, kierunekDetails);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKierunek(@PathVariable Long id) {
        kierunekService.deleteKierunek(id);
        return ResponseEntity.noContent().build();
    }
}