package com.biblioteca.service.impl;
import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.PrestamoResponse;
import com.biblioteca.model.Ejemplar;
import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.EjemplarRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.service.PrestamoService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class PrestamoServiceImpl implements PrestamoService {
    private final PrestamoRepository prestamoRepository;
    private final EjemplarRepository ejemplarRepository;
    
    public PrestamoServiceImpl(PrestamoRepository prestamoRepository, EjemplarRepository ejemplarRepository) {
        this.prestamoRepository = prestamoRepository;
        this.ejemplarRepository = ejemplarRepository;
    }
    
    @Override
    public PrestamoResponse crearPrestamo(PrestamoRequest request) {
        Ejemplar ejemplar = ejemplarRepository.findById(request.getEjemplarId())
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));
                
        if (!"DISPONIBLE".equalsIgnoreCase(ejemplar.getEstado())) {
            throw new RuntimeException("El ejemplar no está DISPONIBLE");
        }
        
        ejemplar.setEstado("PRESTADO");
        ejemplarRepository.save(ejemplar);
        
        Prestamo prestamo = new Prestamo();
        prestamo.setUsuarioId(request.getUsuarioId());
        prestamo.setEjemplarId(request.getEjemplarId());
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucionEsperada(request.getFechaDevolucionEsperada());
        prestamo.setEstado("ACTIVO");
        
        Prestamo guardado = prestamoRepository.save(prestamo);
        return mapToResponse(guardado);
    }
    
    @Override
    public PrestamoResponse registrarDevolucion(String id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + id));
                
        prestamo.setEstado("DEVUELTO");
        prestamo.setFechaDevolucionReal(LocalDate.now());
        
        Ejemplar ejemplar = ejemplarRepository.findById(prestamo.getEjemplarId())
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));
                
        ejemplar.setEstado("DISPONIBLE");
        ejemplarRepository.save(ejemplar);
        
        Prestamo actualizado = prestamoRepository.save(prestamo);
        return mapToResponse(actualizado);
    }
    
    @Override
    public PrestamoResponse consultarPrestamo(String id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + id));
        return mapToResponse(prestamo);
    }
    
    @Override
    public List<PrestamoResponse> listarPrestamos() {
        return prestamoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public PrestamoResponse actualizarPrestamo(String id, PrestamoRequest request) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + id));
                
        if (!prestamo.getEjemplarId().equals(request.getEjemplarId())) {
            Ejemplar oldEjemplar = ejemplarRepository.findById(prestamo.getEjemplarId()).orElse(null);
            if (oldEjemplar != null) {
                oldEjemplar.setEstado("DISPONIBLE");
                ejemplarRepository.save(oldEjemplar);
            }
            Ejemplar newEjemplar = ejemplarRepository.findById(request.getEjemplarId())
                    .orElseThrow(() -> new RuntimeException("Nuevo Ejemplar no encontrado"));
            newEjemplar.setEstado("PRESTADO");
            ejemplarRepository.save(newEjemplar);
            prestamo.setEjemplarId(request.getEjemplarId());
        }
        
        prestamo.setUsuarioId(request.getUsuarioId());
        prestamo.setFechaDevolucionEsperada(request.getFechaDevolucionEsperada());
        
        Prestamo actualizado = prestamoRepository.save(prestamo);
        return mapToResponse(actualizado);
    }
    
    @Override
    public void eliminarPrestamo(String id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + id));
                
        if ("ACTIVO".equalsIgnoreCase(prestamo.getEstado())) {
            Ejemplar ejemplar = ejemplarRepository.findById(prestamo.getEjemplarId()).orElse(null);
            if (ejemplar != null) {
                ejemplar.setEstado("DISPONIBLE");
                ejemplarRepository.save(ejemplar);
            }
        }
        prestamoRepository.deleteById(id);
    }
    
    private PrestamoResponse mapToResponse(Prestamo prestamo) {
        return new PrestamoResponse(
                prestamo.getId(),
                prestamo.getUsuarioId(),
                prestamo.getEjemplarId(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaDevolucionEsperada(),
                prestamo.getFechaDevolucionReal(),
                prestamo.getEstado()
        );
    }
}
