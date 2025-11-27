/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda.pkg2.controlador;

import agenda.pkg2.dao.INotaDAO;
import agenda.pkg2.modelo.Nota;
import agenda.pkg2.modelo.ValidacionException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

/**
 * Maneja la lógica de negocio de la Nota.
 * Demuestra: Herencia, ArrayList, Mapas (HashMap), HashSet (Relación 1 a N),
 * Excepciones, Comodines e Interfaces Genéricas.
 */
public class NotaController extends AbstractController {

    // Inyección de dependencia (Principio DIP: depende de la Interfaz, no de la implementación)
    private final INotaDAO notaDAO;

    // ArrayList para manejar las notas (ilustra la interfaz genérica List<Nota>)
    private List<Nota> notasActuales;

    // Mapa para ilustrar el uso de Mapas (HashMap)
    private Map<String, String> configuracion;
    
    // HashSet para ilustrar el uso de HashSet (Relación 1 a N)
    private Set<String> etiquetas;

    /**
     * Constructor con inyección del DAO.
     */
    public NotaController(INotaDAO notaDAO) {
        this.notaDAO = notaDAO;
        this.notasActuales = new ArrayList<>();
        this.configuracion = new HashMap<>();
        this.etiquetas = new HashSet<>();
        
        configuracion.put("appName", "SingleNoteApp");
        etiquetas.add("Importante");
        etiquetas.add("Pendiente");
    }

    /**
     * Implementación del método abstracto de la superclase.
     */
    @Override
    public void inicializar() {
        System.out.println("Controller inicializado. App: " + configuracion.get("appName"));
    }

    /**
     * Guarda la nota después de realizar las validaciones.
     * @param titulo Título de la nota.
     * @param contenido Contenido de la nota.
     * @param fecha Fecha de la nota.
     * @throws ValidacionException Si el título está vacío.
     * @throws IOException Si ocurre un error de persistencia.
     */
    public void guardar(String titulo, String contenido, LocalDate fecha) throws ValidacionException, IOException {
        // Validación requerida (Validar título no vacío)
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new ValidacionException("El Título de la nota es obligatorio.");
        }

        Nota notaAGuardar = new Nota(titulo, contenido, fecha);

        // Se actualiza el ArrayList (para mantener la lógica de negocio en el controller)
        if (!notasActuales.isEmpty()) {
            notasActuales.set(0, notaAGuardar);
        } else {
            notasActuales.add(notaAGuardar);
        }

        // Delega la persistencia al DAO
        notaDAO.guardarNota(notaAGuardar);
    }

    /**
     * Carga la nota desde el DAO.
     * @return La nota cargada o una nota nueva si no se pudo cargar.
     */
    public Nota cargar() {
        try {
            Nota notaCargada = notaDAO.cargarNota();
            if (notaCargada != null) {
                // Actualiza la lista interna con la nota cargada
                if (notasActuales.isEmpty()) {
                    notasActuales.add(notaCargada);
                } else {
                    notasActuales.set(0, notaCargada);
                }
                return notaCargada;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Advertencia: Fallo al cargar el archivo persistente. Iniciando nota limpia.");
        }

        // Si falló la carga o no hay archivo, devuelve una nota limpia
        Nota nuevaNota = new Nota("", "", LocalDate.now());
        if (notasActuales.isEmpty()) {
            notasActuales.add(nuevaNota);
        } else {
            notasActuales.set(0, nuevaNota);
        }
        return nuevaNota;
    }

    /**
     * Borra el archivo de persistencia y limpia la lista de notas. (Requisito: Botón Limpiar).
     */
    public void limpiar() {
        notaDAO.eliminarNota();
        notasActuales.clear(); // Limpia la lista en el controller
    }

    /**
     * Ejemplo de uso de Comodines e Interfaces Genéricas.
     * El comodín sin límite superior (`List<?>`) permite imprimir cualquier tipo de lista.
     * @param lista Cualquier lista de objetos.
     */
    public void imprimirListaGenerica(List<?> lista) {
        System.out.println("\n--- Demostración de Comodines ---");
        for (Object item : lista) {
            System.out.println("Elemento: " + item.toString());
        }
        System.out.println("--- Fin de Comodines ---\n");
    }
}