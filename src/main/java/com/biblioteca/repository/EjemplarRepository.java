package com.biblioteca.repository;
import com.biblioteca.model.Ejemplar;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface EjemplarRepository extends MongoRepository<Ejemplar, String> {
    List<Ejemplar> findByLibroId(String libroId);
    List<Ejemplar> findByEstado(String estado);
    Optional<Ejemplar> findByCodigoEjemplar(String codigoEjemplar);
    List<Ejemplar> findByLibroIdAndEstado(String libroId, String estado);
}
