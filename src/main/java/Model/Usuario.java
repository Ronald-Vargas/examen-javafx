package Model;



public class Usuario {
    private String nombre;
    private String apellido;
    private String username;
    private String rol;

    public Usuario(String nombre, String apellido, String username, String rol) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.username = username;
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getUsername() { return username; }
    public String getRol() { return rol; }

    @Override
    public String toString() {
        return username + " - " + nombre + " " + apellido + " (" + rol + ")";
    }
}
