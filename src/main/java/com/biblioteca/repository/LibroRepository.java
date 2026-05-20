package com.biblioteca.repository;
import com.biblioteca.model.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface LibroRepository extends MongoRepository<Libro, String> {
    Optional<Libro> findByIsbn(String isbn);
}
