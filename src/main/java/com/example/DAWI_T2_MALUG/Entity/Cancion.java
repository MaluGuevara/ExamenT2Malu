package com.example.DAWI_T2_MALUG.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "cancion")
public class Cancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCancion;

    @Column(name = "titulo", length = 150,unique = true, nullable = false)
    private String titulo;

    @Column(name = "duracion_segundos", length = 50, nullable = false)
    private Integer duracion_segundos;

    @Column(name = "fecha_lanzamiento")
    private LocalDate fecha_lanzamiento;

    @Column(name = "numero_reproducciones")
    private Integer numero_reproducciones;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_artista", nullable = false)
    public Artista artista;

    public Cancion() {
    }

    public Cancion(Long idCancion, String titulo, Integer duracion_segundos, LocalDate fecha_lanzamiento, Integer numero_reproducciones, Artista artista) {
        this.idCancion = idCancion;
        this.titulo = titulo;
        this.duracion_segundos = duracion_segundos;
        this.fecha_lanzamiento = fecha_lanzamiento;
        this.numero_reproducciones = numero_reproducciones;
        this.artista = artista;
    }

    public Long getIdCancion() {
        return idCancion;
    }

    public void setIdCancion(Long idCancion) {
        this.idCancion = idCancion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getDuracion_segundos() {
        return duracion_segundos;
    }

    public void setDuracion_segundos(Integer duracion_segundos) {
        this.duracion_segundos = duracion_segundos;
    }

    public LocalDate getFecha_lanzamiento() {
        return fecha_lanzamiento;
    }

    public void setFecha_lanzamiento(LocalDate fecha_lanzamiento) {
        this.fecha_lanzamiento = fecha_lanzamiento;
    }

    public Integer getNumero_reproducciones() {
        return numero_reproducciones;
    }

    public void setNumero_reproducciones(Integer numero_reproducciones) {
        this.numero_reproducciones = numero_reproducciones;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }
}