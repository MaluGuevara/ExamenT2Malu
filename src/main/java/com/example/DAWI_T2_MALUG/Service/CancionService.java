package com.example.DAWI_T2_MALUG.Service;

import com.example.DAWI_T2_MALUG.Entity.Artista;
import com.example.DAWI_T2_MALUG.Entity.Cancion;
import com.example.DAWI_T2_MALUG.Repository.ArtistaRepository;
import com.example.DAWI_T2_MALUG.Repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CancionService {

    @Autowired
    private CancionRepository cancionRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

    public Cancion crearCancion(Cancion cancion, Long idArtista) {
        if (cancion.getTitulo() == null || cancion.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la canción es obligatorio");
        }

        Artista artista = artistaRepository.findById(idArtista)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado con ID: " + idArtista));

        Optional<Cancion> existente = cancionRepository.findByTituloAndArtista_IdArtista(
                cancion.getTitulo().trim(), idArtista);
        if (existente.isPresent()) {
            throw new IllegalArgumentException("Ya existe una canción con ese título para este artista");
        }

        cancion.setTitulo(cancion.getTitulo().trim());
        cancion.setArtista(artista);

        return cancionRepository.save(cancion);
    }

    public List<Cancion> listarCanciones() {
        List<Cancion> canciones = new ArrayList<>();
        cancionRepository.findAll().forEach(canciones::add);
        return canciones;
    }

    public Optional<Cancion> obtenerCancionPorId(Long id_cancion) {
        if (id_cancion == null || id_cancion <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return cancionRepository.findById(id_cancion);
    }

    public boolean eliminarCancion(Long id_cancion) {
        if (id_cancion == null || id_cancion <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        if (!cancionRepository.existsById(id_cancion)) {
            return false;
        }
        cancionRepository.deleteById(id_cancion);
        return true;
    }
}