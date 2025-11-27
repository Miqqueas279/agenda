/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda.pkg2.dao;

import agenda.pkg2.modelo.Nota;
import java.io.IOException;

/**
 * Interfaz que define las operaciones de acceso a datos para la entidad Nota.
 * Demuestra: Interface vs abstract (es una interfaz pura), Principios SOLID (ISP e DIP).
 */
public interface INotaDAO {

    /**
     * Guarda el objeto Nota en el medio persistente.
     * @param nota La nota a guardar.
     * @throws IOException Si ocurre un error de E/S (IOException).
     */
    void guardarNota(Nota nota) throws IOException;

    /**
     * Carga la nota guardada desde el medio persistente.
     * @return El objeto Nota cargado, o null si el archivo no existe o está vacío.
     * @throws IOException Si ocurre un error de E/S (IOException).
     * @throws ClassNotFoundException Si la clase de la nota no se encuentra durante la deserialización.
     */
    Nota cargarNota() throws IOException, ClassNotFoundException;

    /**
     * Elimina el archivo de persistencia de la nota. (Requisito: Botón Limpiar).
     * @return true si el archivo fue eliminado exitosamente, false si no existía o falló.
     */
    boolean eliminarNota();
}