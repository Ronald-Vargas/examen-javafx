package Model;

public class NodoAVL {
    public Usuario usuario;
    public NodoAVL izq, der;
    public int altura;

    public NodoAVL(Usuario usuario) {
        this.usuario = usuario;
        this.altura = 1;
    }
}