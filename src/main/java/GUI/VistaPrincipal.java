package GUI;

import Model.ArbolGrupos;
import Model.NodoGrupo;
import Model.Usuario;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class VistaPrincipal {
    private ArbolGrupos arbolGrupos;
    private TabPane tabPane;

    public VistaPrincipal() {
        arbolGrupos = new ArbolGrupos();
        inicializarDatos();
    }

    public void mostrar(Stage primaryStage) {
        primaryStage.setTitle("Sistema de Gestión de Usuarios y Permisos - Active Directory");

        tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        // Crear las 3 pestañas
        Tab tabGrupos = new Tab("Gestión de Grupos");
        PanelGrupos panelGrupos = new PanelGrupos(arbolGrupos);
        tabGrupos.setContent(panelGrupos.crear());

        Tab tabUsuarios = new Tab("Gestión de Usuarios");
        PanelUsuarios panelUsuarios = new PanelUsuarios(arbolGrupos);
        tabUsuarios.setContent(panelUsuarios.crear());

        Tab tabReportes = new Tab("Reportes y Análisis");
        PanelReportes panelReportes = new PanelReportes(arbolGrupos);
        tabReportes.setContent(panelReportes.crear());

        tabPane.getTabs().addAll(tabGrupos, tabUsuarios, tabReportes);

        Scene scene = new Scene(tabPane, 1100, 750);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void inicializarDatos() {
        // Crear estructura de grupos (mínimo 5 grupos)
        arbolGrupos.agregarGrupo("Empresa", "TI");
        arbolGrupos.agregarGrupo("Empresa", "RRHH");
        arbolGrupos.agregarGrupo("Empresa", "Ventas");
        arbolGrupos.agregarGrupo("Empresa", "Marketing");
        arbolGrupos.agregarGrupo("Empresa", "Finanzas");
        arbolGrupos.agregarGrupo("TI", "Desarrollo");
        arbolGrupos.agregarGrupo("TI", "Soporte");

        // Agregar 20 usuarios mínimos
        agregarUsuario("TI", "Juan", "Pérez", "jperez", "Admin");
        agregarUsuario("TI", "Ana", "García", "agarcia", "Editor");
        agregarUsuario("Desarrollo", "Carlos", "López", "clopez", "Editor");
        agregarUsuario("Desarrollo", "María", "Soto", "mariasoto", "Editor");
        agregarUsuario("Desarrollo", "Pedro", "Ramírez", "pramirez", "Lectura");
        agregarUsuario("Soporte", "Luis", "Fernández", "lfernandez", "Editor");
        agregarUsuario("Soporte", "Carmen", "Martínez", "cmartinez", "Lectura");
        agregarUsuario("RRHH", "Laura", "González", "lgonzalez", "Admin");
        agregarUsuario("RRHH", "Diego", "Vargas", "dvargas", "Editor");
        agregarUsuario("RRHH", "Sofia", "Torres", "storres", "Lectura");
        agregarUsuario("Ventas", "Roberto", "Jiménez", "rjimenez", "Editor");
        agregarUsuario("Ventas", "Elena", "Morales", "emorales", "Editor");
        agregarUsuario("Ventas", "Miguel", "Castro", "mcastro", "Lectura");
        agregarUsuario("Ventas", "Patricia", "Ruiz", "pruiz", "Lectura");
        agregarUsuario("Marketing", "Andrea", "Mendoza", "amendoza", "Editor");
        agregarUsuario("Marketing", "Jorge", "Herrera", "jherrera", "Editor");
        agregarUsuario("Marketing", "Valeria", "Ortiz", "vortiz", "Lectura");
        agregarUsuario("Finanzas", "Ricardo", "Delgado", "rdelgado", "Admin");
        agregarUsuario("Finanzas", "Gabriela", "Navarro", "gnavarro", "Editor");
        agregarUsuario("Finanzas", "Fernando", "Silva", "fsilva", "Lectura");
    }

    private void agregarUsuario(String grupo, String nombre, String apellido,
                                String username, String rol) {
        NodoGrupo nodo = arbolGrupos.buscarGrupo(arbolGrupos.getRaiz(), grupo);
        if (nodo != null) {
            nodo.getUsuarios().insertar(new Usuario(nombre, apellido, username, rol));
        }
    }
}
