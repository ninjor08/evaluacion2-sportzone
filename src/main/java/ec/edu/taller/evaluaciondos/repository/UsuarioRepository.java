package ec.edu.taller.evaluaciondos.repository;

import ec.edu.taller.evaluaciondos.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}

