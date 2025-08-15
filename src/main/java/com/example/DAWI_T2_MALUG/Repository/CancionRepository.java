package com.example.DAWI_T2_MALUG.Repository;

import com.example.DAWI_T2_MALUG.Entity.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CancionRepository extends JpaRepository<Cancion, Long> {
    Optional<Cancion> findByTituloAndArtista_IdArtista(String titulo, Long idArtista);
}