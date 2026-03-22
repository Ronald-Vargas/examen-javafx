package Model;

import java.util.List;
import java.util.Map;

public class ArbolGrupos {
    private NodoGrupo raiz;

    public ArbolGrupos() {
        raiz = new NodoGrupo("Empresa");
    }

    public NodoGrupo getRaiz() {
        return raiz;
    }

    // RECURSIVO: Buscar grupo por nombre
    public NodoGrupo buscarGrupo(NodoGrupo nodo, String nombre) {
        if (nodo == null) return null;
        if (nodo.getNombre().equals(nombre)) return nodo;

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            NodoGrupo encontrado = buscarGrupo(subgrupo, nombre);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    public boolean agregarGrupo(String nombrePadre, String nuevoNombre) {
        NodoGrupo padre = buscarGrupo(raiz, nombrePadre);
        if (padre != null) {
            padre.getSubgrupos().add(new NodoGrupo(nuevoNombre));
            return true;
        }
        return false;
    }

    public boolean eliminarGrupo(String nombrePadre, String nombreGrupo) {
        NodoGrupo padre = buscarGrupo(raiz, nombrePadre);
        if (padre != null) {
            padre.getSubgrupos().removeIf(g -> g.getNombre().equals(nombreGrupo));
            return true;
        }
        return false;
    }

    // RECURSIVO: Contar grupos totales
    public int contarGrupos(NodoGrupo nodo) {
        if (nodo == null) return 0;
        int count = 1;
        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            count += contarGrupos(subgrupo);
        }
        return count;
    }

    // RECURSIVO: Contar usuarios totales
    public int contarTodosUsuarios(NodoGrupo nodo) {
        if (nodo == null) return 0;
        int count = nodo.getUsuarios().contarUsuarios();
        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            count += contarTodosUsuarios(subgrupo);
        }
        return count;
    }

    // RECURSIVO: Obtener todos los usuarios del sistema
    public void obtenerTodosUsuarios(NodoGrupo nodo, List<String> resultado) {
        if (nodo == null) return;

        List<Usuario> usuarios = nodo.getUsuarios().obtenerUsuarios();
        for (Usuario u : usuarios) {
            resultado.add(u.toString() + " [Grupo: " + nodo.getNombre() + "]");
        }

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            obtenerTodosUsuarios(subgrupo, resultado);
        }
    }

    // RECURSIVO: Búsqueda global de usuario
    public String buscarUsuarioGlobal(NodoGrupo nodo, String username) {
        if (nodo == null) return null;

        Usuario usuario = nodo.getUsuarios().buscar(username);
        if (usuario != null) {
            return "Usuario encontrado: " + usuario.getUsername() + "\n" +
                    "Nombre: " + usuario.getNombre() + " " + usuario.getApellido() + "\n" +
                    "Grupo: " + nodo.getNombre() + "\n" +
                    "Rol: " + usuario.getRol();
        }

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            String resultado = buscarUsuarioGlobal(subgrupo, username);
            if (resultado != null) return resultado;
        }
        return null;
    }

    // RECURSIVO: Obtener nombres de todos los grupos
    public void obtenerNombresGrupos(NodoGrupo nodo, List<String> lista) {
        if (nodo == null) return;
        lista.add(nodo.getNombre());
        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            obtenerNombresGrupos(subgrupo, lista);
        }
    }

    // RECURSIVO: Grupo con más usuarios
    public String grupoConMasUsuarios(NodoGrupo nodo, int[] max, String[] nombreMax) {
        if (nodo == null) return null;

        int count = nodo.getUsuarios().contarUsuarios();
        if (count > max[0]) {
            max[0] = count;
            nombreMax[0] = nodo.getNombre();
        }

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            grupoConMasUsuarios(subgrupo, max, nombreMax);
        }
        return nombreMax[0];
    }

    // RECURSIVO: Rol más común
    public String rolMasComun(NodoGrupo nodo, Map<String, Integer> conteo) {
        if (nodo == null) return null;

        List<Usuario> usuarios = nodo.getUsuarios().obtenerUsuarios();
        for (Usuario u : usuarios) {
            conteo.put(u.getRol(), conteo.getOrDefault(u.getRol(), 0) + 1);
        }

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            rolMasComun(subgrupo, conteo);
        }

        String rolMax = "N/A";
        int max = 0;
        for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                rolMax = entry.getKey();
            }
        }
        return rolMax;
    }

    // RECURSIVO: Username más largo
    public String usernameMasLargo(NodoGrupo nodo, String[] max) {
        if (nodo == null) return null;

        List<Usuario> usuarios = nodo.getUsuarios().obtenerUsuarios();
        for (Usuario u : usuarios) {
            if (u.getUsername().length() > max[0].length()) {
                max[0] = u.getUsername();
            }
        }

        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            usernameMasLargo(subgrupo, max);
        }
        return max[0];
    }

    // RECURSIVO: Altura máxima de árboles AVL
    public int alturaMaximaAVL(NodoGrupo nodo) {
        if (nodo == null) return 0;

        int maxAltura = nodo.getUsuarios().obtenerAltura();
        for (NodoGrupo subgrupo : nodo.getSubgrupos()) {
            maxAltura = Math.max(maxAltura, alturaMaximaAVL(subgrupo));
        }
        return maxAltura;
    }
}
