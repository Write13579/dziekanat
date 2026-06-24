package polsl.filip.take.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import polsl.filip.take.model.Kierunek;
import polsl.filip.take.service.KierunekService;

@RestController
@RequestMapping("/api/kierunki")
public class KierunekController {

    private final KierunekService kierunekService;

    @Autowired
    public KierunekController(KierunekService kierunekService) {
        this.kierunekService = kierunekService;
    }

    // GET /api/kierunki
    @GetMapping
    public List<Kierunek> getAllKierunki() {
        return kierunekService.getAllKierunki();
    }

    // GET /api/kierunki/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Kierunek> getKierunekById(@PathVariable Long id) {
        return kierunekService.getKierunekById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/kierunki
    @PostMapping
    public Kierunek createKierunek(@RequestBody Kierunek kierunek) {
        return kierunekService.createKierunek(kierunek);
    }

    // PUT /api/kierunki/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Kierunek> updateKierunek(
            @PathVariable Long id,
            @RequestBody Kierunek kierunekDetails) {

        try {
            Kierunek updatedKierunek =
                    kierunekService.updateKierunek(id, kierunekDetails);

            return ResponseEntity.ok(updatedKierunek);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/kierunki/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKierunek(@PathVariable Long id) {
        kierunekService.deleteKierunek(id);
        return ResponseEntity.noContent().build();
    }
}