package com.example.DAWI_T2_MALUG.Service;

import com.example.DAWI_T2_MALUG.Entity.Artista;
import com.example.DAWI_T2_MALUG.Repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {
    @Autowired
    private ArtistaRepository artistaRepository;

    public Artista crearArtista(Artista artista) {
        if (artista.getNombre_artista() == null || artista.getNombre_artista().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artista es obligatorio");
        }

        artista.setNombre_artista(artista.getNombre_artista().trim());

        if (artista.getPais_origen() != null) {
            artista.setPais_origen(artista.getPais_origen().trim());
        }

        if (artista.getGenero_musical() != null) {
            artista.setGenero_musical(artista.getGenero_musical().trim());
        }

        return artistaRepository.save(artista);
    }

    public List<Artista> listarArtistas() {
        List<Artista> artistas = new ArrayList<>();
        artistaRepository.findAll().forEach(artistas::add);
        return artistas;
    }

    public Optional<Artista> obtenerArtistaPorId(Long idArtista) {
        if (idArtista == null || idArtista <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return artistaRepository.findById(idArtista);
    }

    public Artista actualizarArtista(Long idArtista, Artista detalles) {
        Optional<Artista> existenteOpt = artistaRepository.findById(idArtista);
        if (existenteOpt.isEmpty()) {
            throw new RuntimeException("Artista no encontrado con ID: " + idArtista);
        }

        Artista existente = existenteOpt.get();

        if (detalles.getNombre_artista() != null && !detalles.getNombre_artista().trim().isEmpty()) {
            existente.setNombre_artista(detalles.getNombre_artista().trim());
        }
        if (detalles.getPais_origen() != null) {
            existente.setPais_origen(detalles.getPais_origen().trim());
        }
        if (detalles.getGenero_musical() != null) {
            existente.setGenero_musical(detalles.getGenero_musical().trim());
        }
        if (detalles.getFecha_debut() != null) {
            existente.setFecha_debut(detalles.getFecha_debut());
        }

        return artistaRepository.save(existente);
    }

    public boolean eliminarArtista(Long idArtista) {
        if (idArtista == null || idArtista <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        if (!artistaRepository.existsById(idArtista)) {
            return false;
        }
        artistaRepository.deleteById(idArtista);
        return true;
    }
}