package com.example.DAWI_T2_MALUG.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "artista")
public class Artista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idArtista;

    @Column(name = "nombre_artista", length = 100, unique = true, nullable = false)
    private String nombre_artista;

    @Column(name = "pais_origen", length = 50, nullable = false)
    private String pais_origen;

    @Column(name = "genero_musical", length = 50, nullable = false)
    private String genero_musical;

    @Column(name = "fecha_debut")
    private LocalDate fecha_debut;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    List<Cancion> canciones;


    public Artista() {
    }

    public Artista(Long idArtista, String nombre_artista, String pais_origen, String genero_musical, LocalDate fecha_debut, List<Cancion> canciones) {
        this.idArtista = idArtista;
        this.nombre_artista = nombre_artista;
        this.pais_origen = pais_origen;
        this.genero_musical = genero_musical;
        this.fecha_debut = fecha_debut;
        this.canciones = canciones;
    }

    public Long getIdArtista() {
        return idArtista;
    }

    public void setIdArtista(Long idArtista) {
        this.idArtista = idArtista;
    }

    public String getNombre_artista() {
        return nombre_artista;
    }

    public void setNombre_artista(String nombre_artista) {
        this.nombre_artista = nombre_artista;
    }

    public String getPais_origen() {
        return pais_origen;
    }

    public void setPais_origen(String pais_origen) {
        this.pais_origen = pais_origen;
    }

    public String getGenero_musical() {
        return genero_musical;
    }

    public void setGenero_musical(String genero_musical) {
        this.genero_musical = genero_musical;
    }

    public LocalDate getFecha_debut() {
        return fecha_debut;
    }

    public void setFecha_debut(LocalDate fecha_debut) {
        this.fecha_debut = fecha_debut;
    }

    public List<Cancion> getCanciones() {
        return canciones;
    }

    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones;
    }
}