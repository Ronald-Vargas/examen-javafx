package Model;

import java.util.ArrayList;
import java.util.List;

public class NodoGrupo {
    private String nombre;
    private List<NodoGrupo> subgrupos;
    private ArbolAVL usuarios;

    public NodoGrupo(String nombre) {
        this.nombre = nombre;
        this.subgrupos = new ArrayList<>();
        this.usuarios = new ArbolAVL();
    }

    public String getNombre() { return nombre; }
    public List<NodoGrupo> getSubgrupos() { return subgrupos; }
    public ArbolAVL getUsuarios() { return usuarios; }
}

