package ec.edu.taller.evaluaciondos.controller.api;

import ec.edu.taller.evaluaciondos.model.Reserva;
import ec.edu.taller.evaluaciondos.repository.ReservaRepository;
import ec.edu.taller.evaluaciondos.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaApiController {

    private final ReservaRepository reservaRepo;
    private final ReservaService reservaService;

    public ReservaApiController(ReservaRepository reservaRepo, ReservaService reservaService) {
        this.reservaRepo = reservaRepo;
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<Reserva> listar() {
        return reservaRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> buscarPorId(@PathVariable Long id) {
        return reservaRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody @Valid Reserva reserva) {
        try {
            Reserva guardado = reservaService.guardarConRelaciones(reserva);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody @Valid Reserva reserva) {
        if (!reservaRepo.existsById(id)) return ResponseEntity.notFound().build();

        try {
            reserva.setId(id);
            Reserva guardado = reservaService.guardarConRelaciones(reserva);
            return ResponseEntity.ok(guardado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!reservaRepo.existsById(id)) return ResponseEntity.notFound().build();
        reservaRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}


