package Model;

import java.util.ArrayList;
import java.util.List;

public class ArbolAVL {
    private NodoAVL raiz;

    public NodoAVL getRaiz() {
        return raiz;
    }

    private int altura(NodoAVL nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    private int balance(NodoAVL nodo) {
        return nodo == null ? 0 : altura(nodo.izq) - altura(nodo.der);
    }

    private void actualizarAltura(NodoAVL nodo) {
        if (nodo != null) {
            nodo.altura = 1 + Math.max(altura(nodo.izq), altura(nodo.der));
        }
    }

    private NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izq;
        NodoAVL T2 = x.der;
        x.der = y;
        y.izq = T2;
        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    private NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.der;
        NodoAVL T2 = y.izq;
        y.izq = x;
        x.der = T2;
        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }

    private NodoAVL insertarNodo(NodoAVL nodo, Usuario usuario) {
        if (nodo == null) return new NodoAVL(usuario);

        int comparacion = usuario.getUsername().compareTo(nodo.usuario.getUsername());
        if (comparacion < 0) {
            nodo.izq = insertarNodo(nodo.izq, usuario);
        } else if (comparacion > 0) {
            nodo.der = insertarNodo(nodo.der, usuario);
        } else {
            return nodo;
        }

        actualizarAltura(nodo);
        int bal = balance(nodo);

        if (bal > 1 && usuario.getUsername().compareTo(nodo.izq.usuario.getUsername()) < 0) {
            return rotarDerecha(nodo);
        }
        if (bal < -1 && usuario.getUsername().compareTo(nodo.der.usuario.getUsername()) > 0) {
            return rotarIzquierda(nodo);
        }
        if (bal > 1 && usuario.getUsername().compareTo(nodo.izq.usuario.getUsername()) > 0) {
            nodo.izq = rotarIzquierda(nodo.izq);
            return rotarDerecha(nodo);
        }
        if (bal < -1 && usuario.getUsername().compareTo(nodo.der.usuario.getUsername()) < 0) {
            nodo.der = rotarDerecha(nodo.der);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void insertar(Usuario usuario) {
        raiz = insertarNodo(raiz, usuario);
    }

    private NodoAVL minimo(NodoAVL nodo) {
        while (nodo.izq != null) nodo = nodo.izq;
        return nodo;
    }

    private NodoAVL eliminarNodo(NodoAVL nodo, String username) {
        if (nodo == null) return null;

        int comparacion = username.compareTo(nodo.usuario.getUsername());
        if (comparacion < 0) {
            nodo.izq = eliminarNodo(nodo.izq, username);
        } else if (comparacion > 0) {
            nodo.der = eliminarNodo(nodo.der, username);
        } else {
            if (nodo.izq == null || nodo.der == null) {
                nodo = (nodo.izq != null) ? nodo.izq : nodo.der;
            } else {
                NodoAVL temp = minimo(nodo.der);
                nodo.usuario = temp.usuario;
                nodo.der = eliminarNodo(nodo.der, temp.usuario.getUsername());
            }
        }

        if (nodo == null) return null;

        actualizarAltura(nodo);
        int bal = balance(nodo);

        if (bal > 1 && balance(nodo.izq) >= 0) return rotarDerecha(nodo);
        if (bal > 1 && balance(nodo.izq) < 0) {
            nodo.izq = rotarIzquierda(nodo.izq);
            return rotarDerecha(nodo);
        }
        if (bal < -1 && balance(nodo.der) <= 0) return rotarIzquierda(nodo);
        if (bal < -1 && balance(nodo.der) > 0) {
            nodo.der = rotarDerecha(nodo.der);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void eliminar(String username) {
        raiz = eliminarNodo(raiz, username);
    }

    private Usuario buscarNodo(NodoAVL nodo, String username) {
        if (nodo == null) return null;
        int comparacion = username.compareTo(nodo.usuario.getUsername());
        if (comparacion == 0) return nodo.usuario;
        if (comparacion < 0) return buscarNodo(nodo.izq, username);
        return buscarNodo(nodo.der, username);
    }

    public Usuario buscar(String username) {
        return buscarNodo(raiz, username);
    }

    public void inorden(NodoAVL nodo, List<Usuario> lista) {
        if (nodo != null) {
            inorden(nodo.izq, lista);
            lista.add(nodo.usuario);
            inorden(nodo.der, lista);
        }
    }

    public List<Usuario> obtenerUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        inorden(raiz, lista);
        return lista;
    }

    public int contar(NodoAVL nodo) {
        if (nodo == null) return 0;
        return 1 + contar(nodo.izq) + contar(nodo.der);
    }

    public int contarUsuarios() {
        return contar(raiz);
    }

    public int obtenerAltura() {
        return altura(raiz);
    }
}
