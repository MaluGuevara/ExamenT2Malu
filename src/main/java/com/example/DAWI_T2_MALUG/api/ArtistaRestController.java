package com.example.DAWI_T2_MALUG.api;

import com.example.DAWI_T2_MALUG.Entity.Artista;
import com.example.DAWI_T2_MALUG.Service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/artista")
@CrossOrigin(origins = "*")
public class ArtistaRestController {

    @Autowired
    private ArtistaService artistaService;

    @GetMapping
    public ResponseEntity<List<Artista>> getAllArtistas() {
        try {
            List<Artista> artistas = artistaService.listarArtistas();
            return ResponseEntity.ok(artistas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{idArtista}")
    public ResponseEntity<Artista> getArtista(@PathVariable Long idArtista) {
        try {
            Optional<Artista> artista = artistaService.obtenerArtistaPorId(idArtista);
            return artista.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Artista> createArtista(@RequestBody Artista artista) {
        try {
            Artista savedArtista = artistaService.crearArtista(artista);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedArtista);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{idArtista}")
    public ResponseEntity<Artista> updateArtista(@PathVariable Long idArtista, @RequestBody Artista artista) {
        try {
            Artista updatedArtista = artistaService.actualizarArtista(idArtista, artista);
            return ResponseEntity.ok(updatedArtista);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("no encontrado")) {
                return ResponseEntity.notFound().build();
            } else {
                return ResponseEntity.badRequest().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{idArtista}")
    public ResponseEntity<Void> deleteArtista(@PathVariable Long idArtista) {
        try {
            boolean deleted = artistaService.eliminarArtista(idArtista);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}