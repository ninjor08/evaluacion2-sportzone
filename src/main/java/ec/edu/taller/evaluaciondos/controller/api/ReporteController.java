package ec.edu.taller.evaluaciondos.controller.api;

import ec.edu.taller.evaluaciondos.repository.ReservaRepository;
import ec.edu.taller.evaluaciondos.util.ReservaPdfService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReservaRepository reservaRepo;
    private final ReservaPdfService pdfService;

    public ReporteController(ReservaRepository reservaRepo, ReservaPdfService pdfService) {
        this.reservaRepo = reservaRepo;
        this.pdfService = pdfService;
    }

    @GetMapping(value = "/reservas.pdf", produces = "application/pdf")
    public ResponseEntity<byte[]> pdfReservas() {
        byte[] pdf = pdfService.generarListado(reservaRepo.findAll());

        return ResponseEntity.ok()
                .header("Content-Disposition", "inline; filename=reservas.pdf")
                .body(pdf);
    }
}


