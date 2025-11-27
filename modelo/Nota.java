/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda.pkg2.modelo;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Representa una nota con título, contenido y fecha.
 * Implementa Serializable para permitir la persistencia (guardar y cargar el objeto).
 * Demuestra: Clase y Objeto, Constructores y Encapsulamiento, Herencia (de Serializable).
 */
public class Nota implements Serializable {

    // SerialVersionUID para control de versión en la serialización
    private static final long serialVersionUID = 1L;

    // Campos privados para Encapsulamiento
    private String titulo;
    private String contenido;
    private LocalDate fecha;

    /**
     * Constructor por defecto.
     */
    public Nota() {
        this("", "", LocalDate.now()); // Llama al constructor completo
    }

    /**
     * Constructor para inicializar una nota con todos los datos.
     */
    public Nota(String titulo, String contenido, LocalDate fecha) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.fecha = fecha;
    }

    // Métodos Getters y Setters (Encapsulamiento)

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * Sobrescribe toString para una representación legible.
     */
    @Override
    public String toString() {
        return "Nota{" +
               "titulo='" + titulo + '\'' +
               ", contenido='" + contenido + '\'' +
               ", fecha=" + fecha +
               '}';
    }
}