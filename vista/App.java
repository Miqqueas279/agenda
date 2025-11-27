/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda.pkg2.vista;

import agenda.pkg2.controlador.NotaController;
import agenda.pkg2.dao.NotaDAOImpl;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import agenda.pkg2.modelo.Nota;
import agenda.pkg2.modelo.ValidacionException;

import java.io.IOException;
import java.time.LocalDate;

/**
 * Clase principal de la vista (JavaFX).
 * Demuestra: Java FX, manejo de eventos.
 * Sigue el patrón MVC (Vista).
 */
public class App extends Application {

    private NotaController controller;
    private TextField txtTitulo;
    private TextArea txtContenido;
    private DatePicker dpFecha;
    private Label lblMensaje;
    private static final String STYLE_ERROR = "-fx-text-fill: red; -fx-font-weight: bold;";
    private static final String STYLE_SUCCESS = "-fx-text-fill: green; -fx-font-weight: bold;";

    // --- Ciclo de vida de JavaFX ---

    @Override
    public void init() {
        // Inicialización del controlador y DAO.
        this.controller = new NotaController(new NotaDAOImpl());
        this.controller.inicializar();
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Formulario de Nota Única");

        // 1. Inicializar componentes
        txtTitulo = new TextField();
        txtTitulo.setPromptText("Título (Obligatorio)");
        txtContenido = new TextArea();
        txtContenido.setPromptText("Contenido de la nota...");
        txtContenido.setWrapText(true);
        dpFecha = new DatePicker(LocalDate.now());

        Button btnGuardar = new Button("Guardar Nota");
        btnGuardar.setPrefWidth(150);
        Button btnLimpiar = new Button("Limpiar Campos y Archivo");
        btnLimpiar.setPrefWidth(200);

        lblMensaje = new Label("La aplicación se ha iniciado.");
        lblMensaje.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

        // 2. Configurar el layout (GridPane)
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.TOP_CENTER);
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(30, 30, 30, 30));
        grid.setStyle("-fx-background-color: #f4f7f9;");

        // Título y Fecha
        grid.add(new Label("Título:"), 0, 0);
        grid.add(txtTitulo, 1, 0);
        grid.add(new Label("Fecha:"), 0, 1);
        grid.add(dpFecha, 1, 1);
        
        // Contenido (ocupa dos columnas)
        grid.add(new Label("Contenido:"), 0, 2);
        grid.add(txtContenido, 1, 2);
        GridPane.setMargin(txtContenido, new Insets(0, 0, 20, 0));

        // Botones
        HBox hbBtn = new HBox(10);
        hbBtn.setAlignment(Pos.CENTER_RIGHT);
        hbBtn.getChildren().addAll(btnLimpiar, btnGuardar);
        grid.add(hbBtn, 1, 3);
        
        // Mensaje
        grid.add(lblMensaje, 0, 4, 2, 1); // Span de 2 columnas

        // 3. Asignar Eventos
        btnGuardar.setOnAction(e -> handleGuardar());
        btnLimpiar.setOnAction(e -> handleLimpiar());

        // 4. Cargar Nota al Iniciar la App (Requisito)
        cargarNotaInicial();

        Scene scene = new Scene(grid, 500, 450);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    /**
     * Intenta cargar la nota del archivo al iniciar la aplicación.
     */
    private void cargarNotaInicial() {
        Nota notaCargada = controller.cargar();
        if (notaCargada != null) {
            txtTitulo.setText(notaCargada.getTitulo());
            txtContenido.setText(notaCargada.getContenido());
            dpFecha.setValue(notaCargada.getFecha() != null ? notaCargada.getFecha() : LocalDate.now());
            lblMensaje.setText("Nota cargada exitosamente del archivo.");
            lblMensaje.setStyle(STYLE_SUCCESS);
        } else {
            // Inicializar campos si no hay nota guardada
            txtTitulo.setText("");
            txtContenido.setText("");
            dpFecha.setValue(LocalDate.now());
        }
    }

    /**
     * Maneja la acción del botón Guardar.
     */
    private void handleGuardar() {
        try {
            // Obtener datos de la UI
            String titulo = txtTitulo.getText();
            String contenido = txtContenido.getText();
            LocalDate fecha = dpFecha.getValue();

            // Llamar a la lógica del Controller (incluye validación)
            controller.guardar(titulo, contenido, fecha);

            lblMensaje.setText("Nota guardada exitosamente en nota.dat.");
            lblMensaje.setStyle(STYLE_SUCCESS);

        } catch (ValidacionException e) {
            // Captura la excepción personalizada (Validar título no vacío)
            lblMensaje.setText("ERROR: " + e.getMessage());
            lblMensaje.setStyle(STYLE_ERROR);
            txtTitulo.requestFocus(); // Foco en el campo con error
        } catch (IOException e) {
            // Captura errores de E/S
            lblMensaje.setText("ERROR de persistencia: No se pudo guardar el archivo.");
            lblMensaje.setStyle(STYLE_ERROR);
            e.printStackTrace();
        }
    }

    /**
     * Maneja la acción del botón Limpiar.
     */
    private void handleLimpiar() {
        // 1. Limpiar campos
        txtTitulo.setText("");
        txtContenido.setText("");
        dpFecha.setValue(LocalDate.now());

        // 2. Limpiar el archivo (Requisito)
        controller.limpiar();

        lblMensaje.setText("Campos limpiados y archivo 'nota.dat' eliminado.");
        lblMensaje.setStyle(STYLE_SUCCESS);
    }
}