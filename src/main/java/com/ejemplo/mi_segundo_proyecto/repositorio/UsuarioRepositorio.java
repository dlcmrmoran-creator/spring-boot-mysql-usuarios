package com.ejemplo.mi_segundo_proyecto.repositorio;

import com.ejemplo.mi_segundo_proyecto.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
    
    List<Usuario> findByTipoSangre(String tipoSangre);
    List<Usuario> findByEscolaridad(String escolaridad);
    List<Usuario> findByEstaturaGreaterThan(Double estatura);
    List<Usuario> findByEstaturaLessThan(Double estatura);
    List<Usuario> findByEstaturaBetween(Double estaturaMin, Double estaturaMax);
    Usuario findByEmail(String email);
}
