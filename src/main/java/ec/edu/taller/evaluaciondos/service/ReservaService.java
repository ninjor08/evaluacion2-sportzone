package ec.edu.taller.evaluaciondos.service;

import ec.edu.taller.evaluaciondos.model.Instalacion;
import ec.edu.taller.evaluaciondos.model.Reserva;
import ec.edu.taller.evaluaciondos.model.Usuario;
import ec.edu.taller.evaluaciondos.repository.InstalacionRepository;
import ec.edu.taller.evaluaciondos.repository.ReservaRepository;
import ec.edu.taller.evaluaciondos.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepo;
    private final UsuarioRepository usuarioRepo;
    private final InstalacionRepository instalacionRepo;

    public ReservaService(ReservaRepository reservaRepo, UsuarioRepository usuarioRepo, InstalacionRepository instalacionRepo) {
        this.reservaRepo = reservaRepo;
        this.usuarioRepo = usuarioRepo;
        this.instalacionRepo = instalacionRepo;
    }

    public Reserva guardarConRelaciones(Reserva reserva) {
        Long idUsuario = reserva.getUsuario() != null ? reserva.getUsuario().getId() : null;
        Long idInst = reserva.getInstalacion() != null ? reserva.getInstalacion().getId() : null;

        if (idUsuario == null || idInst == null) {
            throw new IllegalArgumentException("Debe enviar idUsuario e idInstalacion");
        }

        Usuario usuario = usuarioRepo.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));

        Instalacion instalacion = instalacionRepo.findById(idInst)
                .orElseThrow(() -> new IllegalArgumentException("Instalación no existe"));

        reserva.setUsuario(usuario);
        reserva.setInstalacion(instalacion);

        return reservaRepo.save(reserva);
    }
}


