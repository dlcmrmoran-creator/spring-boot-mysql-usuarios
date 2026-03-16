package com.ejemplo.mi_segundo_proyecto.controlador;

import com.ejemplo.mi_segundo_proyecto.modelo.Usuario;
import com.ejemplo.mi_segundo_proyecto.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioControlador {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @GetMapping
    public List<Usuario> obtenerTodos() {
        return usuarioRepositorio.findAll();
    }

    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }

    @GetMapping("/{id}")
    public Usuario obtenerPorId(@PathVariable Long id) {
        return usuarioRepositorio.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @PutMapping("/{id}")
    public Usuario actualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario usuarioExistente = usuarioRepositorio.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuarioExistente.setNombre(usuario.getNombre());
        usuarioExistente.setEmail(usuario.getEmail());
        usuarioExistente.setTipoSangre(usuario.getTipoSangre());
        usuarioExistente.setEstatura(usuario.getEstatura());
        usuarioExistente.setEscolaridad(usuario.getEscolaridad());
        usuarioExistente.setFechaNacimiento(usuario.getFechaNacimiento());
        usuarioExistente.setTelefono(usuario.getTelefono());
        usuarioExistente.setDireccion(usuario.getDireccion());

        return usuarioRepositorio.save(usuarioExistente);
    }

    @DeleteMapping("/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioRepositorio.deleteById(id);
        return "Usuario eliminado correctamente";
    }

    @GetMapping("/buscar/tipo-sangre/{tipoSangre}")
    public List<Usuario> buscarPorTipoSangre(@PathVariable String tipoSangre) {
        return usuarioRepositorio.findByTipoSangre(tipoSangre);
    }

    @GetMapping("/buscar/escolaridad/{escolaridad}")
    public List<Usuario> buscarPorEscolaridad(@PathVariable String escolaridad) {
        return usuarioRepositorio.findByEscolaridad(escolaridad);
    }

    @GetMapping("/buscar/estatura/mayor-que/{estatura}")
    public List<Usuario> buscarPorEstaturaMayorQue(@PathVariable Double estatura) {
        return usuarioRepositorio.findByEstaturaGreaterThan(estatura);
    }
}
