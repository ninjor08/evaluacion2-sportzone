package ec.edu.taller.evaluaciondos.controller.api;

import ec.edu.taller.evaluaciondos.model.Instalacion;
import ec.edu.taller.evaluaciondos.repository.InstalacionRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instalaciones")
public class InstalacionApiController {

    private final InstalacionRepository instalacionRepo;

    public InstalacionApiController(InstalacionRepository instalacionRepo) {
        this.instalacionRepo = instalacionRepo;
    }

    @GetMapping
    public List<Instalacion> listar() {
        return instalacionRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instalacion> buscarPorId(@PathVariable Long id) {
        return instalacionRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Instalacion> crear(@RequestBody @Valid Instalacion instalacion) {
        Instalacion guardado = instalacionRepo.save(instalacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instalacion> actualizar(@PathVariable Long id, @RequestBody @Valid Instalacion instalacion) {
        return instalacionRepo.findById(id).map(db -> {
            db.setCapacidad(instalacion.getCapacidad());
            db.setDescripcion(instalacion.getDescripcion());
            return ResponseEntity.ok(instalacionRepo.save(db));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!instalacionRepo.existsById(id)) return ResponseEntity.notFound().build();
        instalacionRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}


