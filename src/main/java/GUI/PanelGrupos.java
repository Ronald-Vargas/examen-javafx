package GUI;

import Model.*;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.List;
public class PanelGrupos {
    private ArbolGrupos arbolGrupos;

    public PanelGrupos(ArbolGrupos arbolGrupos) {
        this.arbolGrupos = arbolGrupos;
    }

    public VBox crear() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.setStyle("-fx-background-color: #f5f5f5;");

        // Título
        Label titulo = new Label("GESTIÓN DE GRUPOS");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Sección: Crear Grupo
        VBox seccionCrear = crearSeccionCrearGrupo();

        // Sección: Eliminar Grupo
        VBox seccionEliminar = crearSeccionEliminarGrupo();

        // Sección: Visualizar Estructura
        VBox seccionVisualizar = crearSeccionVisualizarEstructura();

        panel.getChildren().addAll(
                titulo,
                new Separator(),
                seccionCrear,
                new Separator(),
                seccionEliminar,
                new Separator(),
                seccionVisualizar
        );

        return panel;
    }

    private VBox crearSeccionCrearGrupo() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #3498db; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("➕ Crear Nuevo Grupo");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #3498db;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label lblNombre = new Label("Nombre del Grupo:");
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Ejemplo: Operaciones");

        Label lblPadre = new Label("Grupo Padre:");
        ComboBox<String> cmbPadre = new ComboBox<>();
        actualizarComboGrupos(cmbPadre);

        grid.add(lblNombre, 0, 0);
        grid.add(txtNombre, 1, 0);
        grid.add(lblPadre, 0, 1);
        grid.add(cmbPadre, 1, 1);

        Button btnCrear = new Button("Crear Grupo");
        btnCrear.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
        btnCrear.setOnAction(e -> {
            if (!txtNombre.getText().isEmpty() && cmbPadre.getValue() != null) {
                boolean exito = arbolGrupos.agregarGrupo(cmbPadre.getValue(), txtNombre.getText().trim());
                if (exito) {
                    mostrarAlerta("Éxito", "Grupo creado exitosamente", Alert.AlertType.INFORMATION);
                    txtNombre.clear();
                    actualizarComboGrupos(cmbPadre);
                } else {
                    mostrarAlerta("Error", "No se pudo crear el grupo", Alert.AlertType.ERROR);
                }
            } else {
                mostrarAlerta("Advertencia", "Complete todos los campos", Alert.AlertType.WARNING);
            }
        });

        seccion.getChildren().addAll(lblTitulo, grid, btnCrear);
        return seccion;
    }

    private VBox crearSeccionEliminarGrupo() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #e74c3c; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("🗑️ Eliminar Grupo");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label lblPadre = new Label("Grupo Padre:");
        ComboBox<String> cmbPadre = new ComboBox<>();
        actualizarComboGrupos(cmbPadre);

        Label lblEliminar = new Label("Grupo a Eliminar:");
        TextField txtEliminar = new TextField();
        txtEliminar.setPromptText("Nombre del grupo");

        grid.add(lblPadre, 0, 0);
        grid.add(cmbPadre, 1, 0);
        grid.add(lblEliminar, 0, 1);
        grid.add(txtEliminar, 1, 1);

        Button btnEliminar = new Button("Eliminar Grupo");
        btnEliminar.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        btnEliminar.setOnAction(e -> {
            if (!txtEliminar.getText().isEmpty() && cmbPadre.getValue() != null) {
                Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
                confirmacion.setTitle("Confirmar Eliminación");
                confirmacion.setHeaderText("¿Está seguro de eliminar el grupo?");
                confirmacion.setContentText("Se eliminarán todos los subgrupos y usuarios.");

                if (confirmacion.showAndWait().get() == ButtonType.OK) {
                    boolean exito = arbolGrupos.eliminarGrupo(cmbPadre.getValue(), txtEliminar.getText().trim());
                    if (exito) {
                        mostrarAlerta("Éxito", "Grupo eliminado exitosamente", Alert.AlertType.INFORMATION);
                        txtEliminar.clear();
                        actualizarComboGrupos(cmbPadre);
                    } else {
                        mostrarAlerta("Error", "No se pudo eliminar el grupo", Alert.AlertType.ERROR);
                    }
                }
            } else {
                mostrarAlerta("Advertencia", "Complete todos los campos", Alert.AlertType.WARNING);
            }
        });

        seccion.getChildren().addAll(lblTitulo, grid, btnEliminar);
        return seccion;
    }

    private VBox crearSeccionVisualizarEstructura() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #27ae60; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("🌳 Estructura de Grupos");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");

        Button btnMostrar = new Button("Mostrar Estructura Completa");
        btnMostrar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");

        TextArea areaEstructura = new TextArea();
        areaEstructura.setEditable(false);
        areaEstructura.setPrefRowCount(15);
        areaEstructura.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");

        btnMostrar.setOnAction(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("╔════════════════════════════════════════════╗\n");
            sb.append("║     ESTRUCTURA JERÁRQUICA DE GRUPOS       ║\n");
            sb.append("╚════════════════════════════════════════════╝\n\n");

            mostrarEstructuraRecursiva(arbolGrupos.getRaiz(), 0, sb);

            sb.append("\n════════════════════════════════════════════\n");
            sb.append("Total de grupos: ").append(arbolGrupos.contarGrupos(arbolGrupos.getRaiz())).append("\n");
            sb.append("Total de usuarios: ").append(arbolGrupos.contarTodosUsuarios(arbolGrupos.getRaiz())).append("\n");
            sb.append("════════════════════════════════════════════\n");

            areaEstructura.setText(sb.toString());
        });

        seccion.getChildren().addAll(lblTitulo, btnMostrar, areaEstructura);
        return seccion;
    }

    // MÉTODO RECURSIVO para mostrar la estructura
    private void mostrarEstructuraRecursiva(NodoGrupo nodo, int nivel, StringBuilder sb) {
        if (nodo == null) return;

        // Indentación según el nivel
        for (int i = 0; i < nivel; i++) {
            sb.append("│   ");
        }

        if (nivel > 0) {
            sb.append("├── ");
        }

        sb.append("📁 ").append(nodo.getNombre())
                .append(" (").append(nodo.getUsuarios().contarUsuarios()).append(" usuarios)\n");

        // Recursión para subgrupos
        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            mostrarEstructuraRecursiva(subgrupo, nivel + 1, sb);
        }
    }

    private void actualizarComboGrupos(ComboBox<String> combo) {
        List<String> grupos = new ArrayList<>();
        arbolGrupos.obtenerNombresGrupos(arbolGrupos.getRaiz(), grupos);
        combo.setItems(FXCollections.observableArrayList(grupos));
        if (!grupos.isEmpty()) {
            combo.setValue(grupos.get(0));
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}