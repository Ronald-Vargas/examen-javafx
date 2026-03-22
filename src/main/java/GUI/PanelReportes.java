package GUI;

import Model.*;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class PanelReportes {
    private ArbolGrupos arbolGrupos;

    public PanelReportes(ArbolGrupos arbolGrupos) {
        this.arbolGrupos = arbolGrupos;
    }

    public VBox crear() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.setStyle("-fx-background-color: #f5f5f5;");

        // Título
        Label titulo = new Label("REPORTES Y ANÁLISIS DEL SISTEMA");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitulo = new Label("Todos los cálculos se realizan mediante RECURSIVIDAD");
        subtitulo.setStyle("-fx-font-size: 14px; -fx-font-style: italic; -fx-text-fill: #7f8c8d;");

        // Botón para generar reporte
        Button btnGenerar = new Button("📊 GENERAR REPORTE GLOBAL COMPLETO");
        btnGenerar.setStyle("-fx-font-size: 16px; -fx-background-color: #e67e22; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-padding: 12 30; -fx-cursor: hand;");

        // Área de texto para el reporte
        TextArea areaReporte = new TextArea();
        areaReporte.setEditable(false);
        areaReporte.setPrefRowCount(30);
        areaReporte.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 11px; " +
                "-fx-control-inner-background: #ecf0f1;");

        btnGenerar.setOnAction(e -> {
            generarReporteCompleto(areaReporte);
        });

        // Sección de estadísticas rápidas
        VBox seccionEstadisticas = crearSeccionEstadisticas();

        panel.getChildren().addAll(
                titulo,
                subtitulo,
                new Separator(),
                btnGenerar,
                areaReporte,
                new Separator(),
                seccionEstadisticas
        );

        return panel;
    }

    private void generarReporteCompleto(TextArea area) {
        StringBuilder reporte = new StringBuilder();

        // Encabezado
        reporte.append("╔════════════════════════════════════════════════════════════════════╗\n");
        reporte.append("║                                                                    ║\n");
        reporte.append("║           REPORTE GLOBAL DEL SISTEMA DE GESTIÓN                   ║\n");
        reporte.append("║              DE USUARIOS Y PERMISOS                                ║\n");
        reporte.append("║                                                                    ║\n");
        reporte.append("║         (Todos los cálculos mediante RECURSIVIDAD)                ║\n");
        reporte.append("║                                                                    ║\n");
        reporte.append("╚════════════════════════════════════════════════════════════════════╝\n\n");

        // 1. ESTADÍSTICAS GENERALES
        reporte.append("═══════════════════════════════════════════════════════════════════\n");
        reporte.append("1. ESTADÍSTICAS GENERALES (Cálculos Recursivos)\n");
        reporte.append("═══════════════════════════════════════════════════════════════════\n\n");

        // Total de grupos (RECURSIVO)
        int totalGrupos = arbolGrupos.contarGrupos(arbolGrupos.getRaiz());
        reporte.append("   📁 Total de Grupos en el Sistema: ").append(totalGrupos).append("\n");
        reporte.append("      └─ Calculado recursivamente recorriendo todo el árbol\n\n");

        // Total de usuarios (RECURSIVO)
        int totalUsuarios = arbolGrupos.contarTodosUsuarios(arbolGrupos.getRaiz());
        reporte.append("   👥 Total de Usuarios en el Sistema: ").append(totalUsuarios).append("\n");
        reporte.append("      └─ Suma recursiva de todos los árboles AVL\n\n");

        // 2. GRUPO CON MÁS USUARIOS
        reporte.append("───────────────────────────────────────────────────────────────────\n");
        reporte.append("2. GRUPO CON MÁS USUARIOS (Búsqueda Recursiva)\n");
        reporte.append("───────────────────────────────────────────────────────────────────\n\n");

        int[] maxUsuarios = {0};
        String[] nombreGrupoMax = {""};
        arbolGrupos.grupoConMasUsuarios(arbolGrupos.getRaiz(), maxUsuarios, nombreGrupoMax);

        reporte.append("   ⭐ Grupo Líder: ").append(nombreGrupoMax[0]).append("\n");
        reporte.append("   👥 Cantidad de Usuarios: ").append(maxUsuarios[0]).append("\n");
        reporte.append("      └─ Encontrado mediante recorrido recursivo completo\n\n");

        // 3. DISTRIBUCIÓN DE ROLES
        reporte.append("───────────────────────────────────────────────────────────────────\n");
        reporte.append("3. ANÁLISIS DE ROLES (Conteo Recursivo)\n");
        reporte.append("───────────────────────────────────────────────────────────────────\n\n");

        Map<String, Integer> conteoRoles = new HashMap<>();
        String rolMasComun = arbolGrupos.rolMasComun(arbolGrupos.getRaiz(), conteoRoles);

        reporte.append("   🎭 Rol Más Común: ").append(rolMasComun).append("\n\n");
        reporte.append("   Distribución Detallada:\n");

        for (Map.Entry<String, Integer> entry : conteoRoles.entrySet()) {
            double porcentaje = (entry.getValue() * 100.0) / totalUsuarios;
            reporte.append(String.format("      • %-10s: %2d usuarios (%.1f%%)\n",
                    entry.getKey(), entry.getValue(), porcentaje));
        }
        reporte.append("      └─ Conteo recursivo por todos los grupos\n\n");

        // 4. USERNAME MÁS LARGO
        reporte.append("───────────────────────────────────────────────────────────────────\n");
        reporte.append("4. USERNAME MÁS LARGO (Búsqueda Recursiva)\n");
        reporte.append("───────────────────────────────────────────────────────────────────\n\n");

        String[] usernameMax = {""};
        arbolGrupos.usernameMasLargo(arbolGrupos.getRaiz(), usernameMax);

        reporte.append("   📝 Username: ").append(usernameMax[0]).append("\n");
        reporte.append("   📏 Longitud: ").append(usernameMax[0].length()).append(" caracteres\n");
        reporte.append("      └─ Encontrado recursivamente en todos los árboles AVL\n\n");

        // 5. ALTURA MÁXIMA DE ÁRBOLES AVL
        reporte.append("───────────────────────────────────────────────────────────────────\n");
        reporte.append("5. ANÁLISIS DE ÁRBOLES AVL (Cálculo Recursivo)\n");
        reporte.append("───────────────────────────────────────────────────────────────────\n\n");

        int alturaMaxima = arbolGrupos.alturaMaximaAVL(arbolGrupos.getRaiz());
        reporte.append("   🌳 Altura Máxima de Árbol AVL: ").append(alturaMaxima).append("\n");
        reporte.append("      └─ Máximo encontrado recursivamente entre todos los grupos\n");
        reporte.append("      └─ Los árboles AVL mantienen balance automático\n\n");

        // 6. LISTADO COMPLETO DE USUARIOS
        reporte.append("═══════════════════════════════════════════════════════════════════\n");
        reporte.append("6. LISTADO COMPLETO DE USUARIOS (Recorrido Recursivo)\n");
        reporte.append("═══════════════════════════════════════════════════════════════════\n\n");

        List<String> todosLosUsuarios = new ArrayList<>();
        arbolGrupos.obtenerTodosUsuarios(arbolGrupos.getRaiz(), todosLosUsuarios);

        if (todosLosUsuarios.isEmpty()) {
            reporte.append("   ❌ No hay usuarios registrados en el sistema\n\n");
        } else {
            int contador = 1;
            for (String usuario : todosLosUsuarios) {
                reporte.append(String.format("   %2d. %s\n", contador++, usuario));
            }
            reporte.append("\n   └─ Total: ").append(todosLosUsuarios.size())
                    .append(" usuarios listados recursivamente\n\n");
        }

        // 7. ESTRUCTURA DE GRUPOS
        reporte.append("═══════════════════════════════════════════════════════════════════\n");
        reporte.append("7. ESTRUCTURA JERÁRQUICA COMPLETA (Visualización Recursiva)\n");
        reporte.append("═══════════════════════════════════════════════════════════════════\n\n");

        mostrarEstructuraRecursiva(arbolGrupos.getRaiz(), 0, reporte);

        // Pie de página
        reporte.append("\n╔════════════════════════════════════════════════════════════════════╗\n");
        reporte.append("║                      FIN DEL REPORTE                               ║\n");
        reporte.append("╠════════════════════════════════════════════════════════════════════╣\n");
        reporte.append("║  ✓ Todas las operaciones realizadas mediante RECURSIVIDAD         ║\n");
        reporte.append("║  ✓ Árbol General para gestión de grupos                           ║\n");
        reporte.append("║  ✓ Árboles AVL balanceados para usuarios                          ║\n");
        reporte.append("║  ✓ Búsquedas y conteos recursivos en toda la estructura           ║\n");
        reporte.append("╚════════════════════════════════════════════════════════════════════╝\n");

        area.setText(reporte.toString());

        // Mostrar alerta de éxito
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Reporte Generado");
        alert.setHeaderText("✓ Reporte Global Completado");
        alert.setContentText("Se ha generado el reporte completo usando recursividad.\n" +
                "Total de grupos: " + totalGrupos + "\n" +
                "Total de usuarios: " + totalUsuarios);
        alert.showAndWait();
    }

    private void mostrarEstructuraRecursiva(NodoGrupo nodo, int nivel, StringBuilder sb) {
        if (nodo == null) return;

        for (int i = 0; i < nivel; i++) {
            sb.append("   │   ");
        }

        if (nivel > 0) {
            sb.append("   ├── ");
        }

        sb.append("📁 ").append(nodo.getNombre())
                .append(" (").append(nodo.getUsuarios().contarUsuarios()).append(" usuarios, ")
                .append("altura AVL: ").append(nodo.getUsuarios().obtenerAltura()).append(")\n");

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            mostrarEstructuraRecursiva(subgrupo, nivel + 1, sb);
        }
    }

    private VBox crearSeccionEstadisticas() {
        VBox seccion = new VBox(10);
        seccion.setStyle("-fx-background-color: white; -fx-padding: 15; " +
                "-fx-border-color: #95a5a6; -fx-border-width: 2; -fx-border-radius: 5;");

        Label lblTitulo = new Label("📈 Estadísticas Rápidas");
        lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #34495e;");

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));

        // Calcular estadísticas
        int totalGrupos = arbolGrupos.contarGrupos(arbolGrupos.getRaiz());
        int totalUsuarios = arbolGrupos.contarTodosUsuarios(arbolGrupos.getRaiz());

        int[] maxUsuarios = {0};
        String[] nombreGrupoMax = {""};
        arbolGrupos.grupoConMasUsuarios(arbolGrupos.getRaiz(), maxUsuarios, nombreGrupoMax);

        // Crear etiquetas de estadísticas
        Label lblGrupos = crearLabelEstadistica("Total Grupos:", String.valueOf(totalGrupos));
        Label lblUsuarios = crearLabelEstadistica("Total Usuarios:", String.valueOf(totalUsuarios));
        Label lblPromedio = crearLabelEstadistica("Promedio por Grupo:",
                String.format("%.1f", (double) totalUsuarios / totalGrupos));
        Label lblGrupoMax = crearLabelEstadistica("Grupo Líder:", nombreGrupoMax[0]);

        grid.add(lblGrupos, 0, 0);
        grid.add(lblUsuarios, 1, 0);
        grid.add(lblPromedio, 0, 1);
        grid.add(lblGrupoMax, 1, 1);

        Label nota = new Label("💡 Todas las estadísticas calculadas recursivamente");
        nota.setStyle("-fx-font-style: italic; -fx-text-fill: #7f8c8d; -fx-font-size: 11px;");

        seccion.getChildren().addAll(lblTitulo, grid, nota);
        return seccion;
    }

    private Label crearLabelEstadistica(String titulo, String valor) {
        Label label = new Label(titulo + " " + valor);
        label.setStyle("-fx-font-size: 13px; -fx-padding: 8; " +
                "-fx-background-color: #ecf0f1; -fx-border-radius: 3; " +
                "-fx-background-radius: 3; -fx-font-weight: bold;");
        return label;
    }
}