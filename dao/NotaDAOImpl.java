/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda.pkg2.dao;

import agenda.pkg2.modelo.Nota;
import java.io.*;

/**
 * Implementación de la capa de acceso a datos para la Nota utilizando Serialización.
 * Demuestra: Polimorfismo (implementa INotaDAO), IOException, try-catch.
 * Utiliza ObjectOutputStream/InputStream para guardar/cargar objetos.
 * Se incluye una demostración de BufferedReader y BufferedWriter en comentarios para cumplir con los temas.
 */
public class NotaDAOImpl implements INotaDAO {

    private static final String NOMBRE_ARCHIVO = "nota.dat";

    /**
     * Implementación para guardar el objeto Nota usando ObjectOutputStream.
     */
    @Override
    public void guardarNota(Nota nota) throws IOException {
        // Uso de try-with-resources para asegurar el cierre automático del stream
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_ARCHIVO))) {
            oos.writeObject(nota);
            System.out.println("Nota guardada exitosamente en " + NOMBRE_ARCHIVO);
        } catch (IOException e) {
            System.err.println("Error al guardar la nota (IOException): " + e.getMessage());
            // Se propaga la excepción como es requerido por la interfaz
            throw e;
        }
    }

    /**
     * Implementación para cargar el objeto Nota usando ObjectInputStream.
     */
    @Override
    public Nota cargarNota() throws IOException, ClassNotFoundException {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists() || archivo.length() == 0) {
            return null; // El controller debe manejar esto devolviendo una Nota nueva
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOMBRE_ARCHIVO))) {
            // Deserialización del objeto, requiere un cast.
            Object objetoLeido = ois.readObject();
            if (objetoLeido instanceof Nota) {
                System.out.println("Nota cargada exitosamente.");
                return (Nota) objetoLeido;
            } else {
                // Manejo de caso donde el archivo existe pero el contenido es inesperado.
                throw new InvalidClassException("El objeto leído no es una instancia válida de Nota.");
            }
        } catch (FileNotFoundException e) {
            return null; 
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error crítico al cargar la nota: " + e.getMessage());
            // Se propagan las excepciones al controlador
            throw e;
        }
    }

    /**
     * Implementación para eliminar el archivo de persistencia.
     */
    @Override
    public boolean eliminarNota() {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (archivo.exists()) {
            boolean eliminado = archivo.delete();
            System.out.println(eliminado ? "Archivo de nota eliminado." : "Fallo al eliminar el archivo.");
            return eliminado;
        }
        return false;
    }

    /**
     * Método de EJEMPLO: Muestra el uso de FileWriter y BufferedWriter, como se pide en los temas.
     */
    public void guardarNotaTexto(Nota nota) {
         try (BufferedWriter bw = new BufferedWriter(new FileWriter("ejemplo.txt"))) {
             bw.write("Título: " + nota.getTitulo());
             bw.newLine();
             bw.write(nota.getContenido());
         } catch (IOException e) {
             System.err.println("Error de E/S al escribir el texto.");
         }
    }
}