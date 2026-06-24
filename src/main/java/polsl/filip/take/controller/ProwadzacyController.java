package polsl.filip.take.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Prowadzacy;
import polsl.filip.take.service.ProwadzacyService;

@RestController
@RequestMapping("/api/prowadzacy")
public class ProwadzacyController {

    private final ProwadzacyService service;

    public ProwadzacyController(ProwadzacyService service) {
        this.service = service;
    }

    // READ ALL
    @GetMapping
    public List<Prowadzacy> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Prowadzacy> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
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
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/filtr")
    public List<Prowadzacy> getByKatedraAndTytul(
            @RequestParam String katedra,
            @RequestParam String tytul) {
        return service.getByKatedraAndTytul(katedra, tytul);
    }
}