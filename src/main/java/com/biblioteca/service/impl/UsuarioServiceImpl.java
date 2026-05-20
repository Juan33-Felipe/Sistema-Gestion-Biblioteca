package com.biblioteca.service.impl;

import com.biblioteca.dto.BibliotecarioRequest;
import com.biblioteca.dto.EstudianteRequest;
import com.biblioteca.dto.ProfesorRequest;
import com.biblioteca.dto.UsuarioRequest;
import com.biblioteca.dto.UsuarioResponse;
import com.biblioteca.model.Bibliotecario;
import com.biblioteca.model.Estudiante;
import com.biblioteca.model.Profesor;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;
import com.biblioteca.service.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuarioResponse crearUsuario(UsuarioRequest request) {
        Usuario usuario = buildUsuario(null, request);
        Usuario guardado = usuarioRepository.save(usuario);
        return mapToResponse(guardado);
    }

    @Override
    public UsuarioResponse actualizarUsuario(String id, UsuarioRequest request) {
        usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));

        Usuario usuario = buildUsuario(id, request);
        Usuario actualizado = usuarioRepository.save(usuario);
        return mapToResponse(actualizado);
    }

    @Override
    public void eliminarUsuario(String id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    @Override
    public UsuarioResponse consultarUsuario(String id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        return mapToResponse(usuario);
    }

    @Override
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private Usuario buildUsuario(String id, UsuarioRequest request) {
        String tipo = request.getTipoUsuario();

        if ("Estudiante".equalsIgnoreCase(tipo)) {
            Estudiante e = new Estudiante();
            e.setId(id);
            e.setNombre(request.getNombre());
            e.setCorreo(request.getCorreo());
            e.setTipoUsuario("Estudiante");
            if (request instanceof EstudianteRequest er) {
                e.setCodigoEstudiante(er.getCodigoEstudiante());
                e.setPrograma(er.getPrograma());
            }
            return e;

        } else if ("Profesor".equalsIgnoreCase(tipo)) {
            Profesor p = new Profesor();
            p.setId(id);
            p.setNombre(request.getNombre());
            p.setCorreo(request.getCorreo());
            p.setTipoUsuario("Profesor");
            if (request instanceof ProfesorRequest pr) {
                p.setCodigoProfesor(pr.getCodigoProfesor());
                p.setFacultad(pr.getFacultad());
            }
            return p;

        } else if ("Bibliotecario".equalsIgnoreCase(tipo)) {
            Bibliotecario b = new Bibliotecario();
            b.setId(id);
            b.setNombre(request.getNombre());
            b.setCorreo(request.getCorreo());
            b.setTipoUsuario("Bibliotecario");
            if (request instanceof BibliotecarioRequest br) {
                b.setCodigoEmpleado(br.getCodigoEmpleado());
                b.setTurno(br.getTurno());
            }
            return b;

        } else {
            throw new RuntimeException("tipoUsuario inválido. Use: Estudiante, Profesor o Bibliotecario");
        }
    }

    private UsuarioResponse mapToResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getTipoUsuario()
        );
    }
}

