package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Oceny;
import polsl.filip.take.service.OcenyService;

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
    public ResponseEntity<Oceny> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(ocenyService.getById(id));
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