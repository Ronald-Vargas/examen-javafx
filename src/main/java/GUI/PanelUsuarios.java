package GUI;

import Model.*;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.List;

public class PanelUsuarios {
    private ArbolGrupos arbolGrupos;

    public PanelUsuarios(ArbolGrupos arbolGrupos) {
        this.arbolGrupos = arbolGrupos;
    }

    public ScrollPane crear() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.setStyle("-fx-background-color: #f5f5f5;");

        // Título
        Label titulo = new Label("GESTIÓN DE USUARIOS");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Sección: Registrar Usuario
        VBox seccionRegistrar = crearSeccionRegistrarUsuario();

        // Sección: Buscar Usuario Global
        VBox seccionBuscar = crearSeccionBuscarUsuario();

        // Sección: Eliminar Usuario
        VBox seccionEliminar = crearSeccionEliminarUsuario();

        // Sección: Mostrar Usuarios de un Grupo
        VBox seccionMostrar = crearSeccionMostrarUsuarios();

        panel.getChildren().addAll(
                titulo,
                new Separator(),
                seccionRegistrar,
                new Separator(),
                seccionBuscar,
                new Separator(),
                seccionEliminar,
                new Separator(),
                seccionMostrar
        );

        ScrollPane scroll = new ScrollPane(panel);
        scroll.setFitToWidth(true);
        return scroll;
    }

    private VBox crearSeccionRegistrarUsuario() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #2ecc71; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("➕ Registrar Nuevo Usuario");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2ecc71;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label lblGrupo = new Label("Grupo:");
        ComboBox<String> cmbGrupo = new ComboBox<>();
        actualizarComboGrupos(cmbGrupo);

        Label lblNombre = new Label("Nombre:");
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        Label lblApellido = new Label("Apellido:");
        TextField txtApellido = new TextField();
        txtApellido.setPromptText("Apellido");

        Label lblUsername = new Label("Username:");
        TextField txtUsername = new TextField();
        txtUsername.setPromptText("usuario123");

        Label lblRol = new Label("Rol:");
        ComboBox<String> cmbRol = new ComboBox<>(
                FXCollections.observableArrayList("Admin", "Editor", "Lectura")
        );
        cmbRol.setValue("Lectura");

        grid.add(lblGrupo, 0, 0);
        grid.add(cmbGrupo, 1, 0);
        grid.add(lblNombre, 0, 1);
        grid.add(txtNombre, 1, 1);
        grid.add(lblApellido, 0, 2);
        grid.add(txtApellido, 1, 2);
        grid.add(lblUsername, 0, 3);
        grid.add(txtUsername, 1, 3);
        grid.add(lblRol, 0, 4);
        grid.add(cmbRol, 1, 4);

        Button btnRegistrar = new Button("Registrar Usuario");
        btnRegistrar.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20;");

        btnRegistrar.setOnAction(e -> {
            if (validarCamposUsuario(txtNombre, txtApellido, txtUsername, cmbGrupo)) {
                NodoGrupo grupo = arbolGrupos.buscarGrupo(arbolGrupos.getRaiz(), cmbGrupo.getValue());
                if (grupo != null) {
                    Usuario nuevoUsuario = new Usuario(
                            txtNombre.getText().trim(),
                            txtApellido.getText().trim(),
                            txtUsername.getText().trim(),
                            cmbRol.getValue()
                    );

                    // Verificar si el usuario ya existe
                    if (grupo.getUsuarios().buscar(txtUsername.getText().trim()) != null) {
                        mostrarAlerta("Error", "El username ya existe en este grupo", Alert.AlertType.ERROR);
                        return;
                    }

                    grupo.getUsuarios().insertar(nuevoUsuario);
                    mostrarAlerta("Éxito", "Usuario registrado exitosamente en el árbol AVL", Alert.AlertType.INFORMATION);

                    // Limpiar campos
                    txtNombre.clear();
                    txtApellido.clear();
                    txtUsername.clear();
                    cmbRol.setValue("Lectura");
                }
            } else {
                mostrarAlerta("Advertencia", "Complete todos los campos", Alert.AlertType.WARNING);
            }
        });

        seccion.getChildren().addAll(lblTitulo, grid, btnRegistrar);
        return seccion;
    }

    private VBox crearSeccionBuscarUsuario() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #3498db; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("🔍 Buscar Usuario Global (Recursivo)");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #3498db;");

        HBox busquedaBox = new HBox(10);
        TextField txtBuscar = new TextField();
        txtBuscar.setPromptText("Ingrese username a buscar");
        txtBuscar.setPrefWidth(300);

        Button btnBuscar = new Button("Buscar en Todos los Grupos");
        btnBuscar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");

        busquedaBox.getChildren().addAll(txtBuscar, btnBuscar);

        TextArea areaResultado = new TextArea();
        areaResultado.setEditable(false);
        areaResultado.setPrefRowCount(6);
        areaResultado.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");

        btnBuscar.setOnAction(e -> {
            if (!txtBuscar.getText().isEmpty()) {
                // Búsqueda global recursiva
                String resultado = arbolGrupos.buscarUsuarioGlobal(
                        arbolGrupos.getRaiz(),
                        txtBuscar.getText().trim()
                );

                if (resultado != null) {
                    areaResultado.setText("═══════════════════════════════════\n" +
                            resultado + "\n" +
                            "═══════════════════════════════════\n" +
                            "✓ Búsqueda realizada recursivamente");
                    areaResultado.setStyle("-fx-text-fill: green; -fx-font-family: 'Courier New';");
                } else {
                    areaResultado.setText("❌ Usuario no encontrado en ningún grupo\n\n" +
                            "Se buscó recursivamente en toda la estructura");
                    areaResultado.setStyle("-fx-text-fill: red; -fx-font-family: 'Courier New';");
                }
            } else {
                mostrarAlerta("Advertencia", "Ingrese un username para buscar", Alert.AlertType.WARNING);
            }
        });

        seccion.getChildren().addAll(lblTitulo, busquedaBox, areaResultado);
        return seccion;
    }

    private VBox crearSeccionEliminarUsuario() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #e74c3c; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("🗑️ Eliminar Usuario");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label lblGrupo = new Label("Grupo:");
        ComboBox<String> cmbGrupo = new ComboBox<>();
        actualizarComboGrupos(cmbGrupo);

        Label lblUsername = new Label("Username:");
        TextField txtUsername = new TextField();
        txtUsername.setPromptText("Username a eliminar");

        grid.add(lblGrupo, 0, 0);
        grid.add(cmbGrupo, 1, 0);
        grid.add(lblUsername, 0, 1);
        grid.add(txtUsername, 1, 1);

        Button btnEliminar = new Button("Eliminar Usuario del AVL");
        btnEliminar.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");

        btnEliminar.setOnAction(e -> {
            if (!txtUsername.getText().isEmpty() && cmbGrupo.getValue() != null) {
                NodoGrupo grupo = arbolGrupos.buscarGrupo(arbolGrupos.getRaiz(), cmbGrupo.getValue());
                if (grupo != null) {
                    Usuario usuario = grupo.getUsuarios().buscar(txtUsername.getText().trim());
                    if (usuario != null) {
                        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
                        confirmacion.setTitle("Confirmar Eliminación");
                        confirmacion.setHeaderText("¿Eliminar usuario del árbol AVL?");
                        confirmacion.setContentText("Usuario: " + usuario.toString());

                        if (confirmacion.showAndWait().get() == ButtonType.OK) {
                            grupo.getUsuarios().eliminar(txtUsername.getText().trim());
                            mostrarAlerta("Éxito", "Usuario eliminado del árbol AVL", Alert.AlertType.INFORMATION);
                            txtUsername.clear();
                        }
                    } else {
                        mostrarAlerta("Error", "Usuario no encontrado en este grupo", Alert.AlertType.ERROR);
                    }
                }
            } else {
                mostrarAlerta("Advertencia", "Complete todos los campos", Alert.AlertType.WARNING);
            }
        });

        seccion.getChildren().addAll(lblTitulo, grid, btnEliminar);
        return seccion;
    }

    private VBox crearSeccionMostrarUsuarios() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #9b59b6; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("📋 Mostrar Usuarios de un Grupo (Recorrido Inorden)");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #9b59b6;");

        HBox controlBox = new HBox(10);
        ComboBox<String> cmbGrupo = new ComboBox<>();
        actualizarComboGrupos(cmbGrupo);
        cmbGrupo.setPrefWidth(200);

        Button btnMostrar = new Button("Mostrar Usuarios (Inorden AVL)");
        btnMostrar.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-weight: bold;");

        controlBox.getChildren().addAll(new Label("Seleccione Grupo:"), cmbGrupo, btnMostrar);

        TextArea areaUsuarios = new TextArea();
        areaUsuarios.setEditable(false);
        areaUsuarios.setPrefRowCount(12);
        areaUsuarios.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 11px;");

        btnMostrar.setOnAction(e -> {
            if (cmbGrupo.getValue() != null) {
                NodoGrupo grupo = arbolGrupos.buscarGrupo(arbolGrupos.getRaiz(), cmbGrupo.getValue());
                if (grupo != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("╔═══════════════════════════════════════════════╗\n");
                    sb.append("║  USUARIOS EN: ").append(grupo.getNombre()).append("\n");
                    sb.append("╠═══════════════════════════════════════════════╣\n");
                    sb.append("║  Recorrido: INORDEN (Árbol AVL ordenado)     ║\n");
                    sb.append("║  Altura del árbol: ").append(grupo.getUsuarios().obtenerAltura()).append("                          ║\n");
                    sb.append("║  Total usuarios: ").append(grupo.getUsuarios().contarUsuarios()).append("                           ║\n");
                    sb.append("╚═══════════════════════════════════════════════╝\n\n");

                    List<Usuario> usuarios = grupo.getUsuarios().obtenerUsuarios();

                    if (usuarios.isEmpty()) {
                        sb.append("❌ No hay usuarios en este grupo\n");
                    } else {
                        int contador = 1;
                        for (Usuario u : usuarios) {
                            sb.append(String.format("%2d. ", contador++));
                            sb.append(u.toString()).append("\n");
                        }
                    }

                    sb.append("\n───────────────────────────────────────────────\n");
                    sb.append("✓ Usuarios ordenados alfabéticamente por username\n");
                    sb.append("✓ Estructura balanceada (AVL)\n");

                    areaUsuarios.setText(sb.toString());
                }
            } else {
                mostrarAlerta("Advertencia", "Seleccione un grupo", Alert.AlertType.WARNING);
            }
        });

        seccion.getChildren().addAll(lblTitulo, controlBox, areaUsuarios);
        return seccion;
    }

    private boolean validarCamposUsuario(TextField nombre, TextField apellido,
                                         TextField username, ComboBox<String> grupo) {
        return !nombre.getText().isEmpty() &&
                !apellido.getText().isEmpty() &&
                !username.getText().isEmpty() &&
                grupo.getValue() != null;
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
