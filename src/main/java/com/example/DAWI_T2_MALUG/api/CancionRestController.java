package com.example.DAWI_T2_MALUG.api;

import com.example.DAWI_T2_MALUG.Entity.Cancion;
import com.example.DAWI_T2_MALUG.Service.CancionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cancion")
@CrossOrigin(origins = "*")
public class CancionRestController {

    @Autowired
    private CancionService cancionService;

    @GetMapping
    public ResponseEntity<List<Cancion>> getAllCanciones() {
        try {
            List<Cancion> canciones = cancionService.listarCanciones();
            return ResponseEntity.ok(canciones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> getCancion(@PathVariable Long id_cancion) {
        try {
            Optional<Cancion> cancion = cancionService.obtenerCancionPorId(id_cancion);
            return cancion.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Cancion> createCancion(@RequestParam Long idArtista, @RequestBody Cancion cancion) {
        try {
            Cancion savedCancion = cancionService.crearCancion(cancion, idArtista);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCancion);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id_cancion}")
    public ResponseEntity<Void> deleteCancion(@PathVariable Long id_cancion ) {
        try {
            boolean deleted = cancionService.eliminarCancion(id_cancion);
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