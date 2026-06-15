package polsl.filip.take.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Przedmioty;
import polsl.filip.take.service.PrzedmiotyService;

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
    public ResponseEntity<Przedmioty> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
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