/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda.pkg2.modelo;

/**
 * Excepción personalizada para manejar errores de validación.
 * Demuestra el uso de Excepciones.
 */
public class ValidacionException extends Exception {

    /**
     * Constructor que toma un mensaje de error.
     * @param mensaje El mensaje que describe el error de validación.
     */
    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}