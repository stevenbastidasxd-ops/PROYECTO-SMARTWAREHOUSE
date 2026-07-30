package smartwarehouse.model;

public class Usuario extends Entidad {
    private String username, nombreCompleto, password, rol;
    
    // Ahora el constructor recibe los 5 parámetros incluyendo el nombre completo
    public Usuario(int id, String username, String nombreCompleto, String password, String rol) {
        super(id); 
        this.username = username; 
        this.nombreCompleto = nombreCompleto; 
        this.password = password; 
        this.rol = rol;
    }
    
    public String getUsername() { return username; }
    public String getNombreCompleto() { return nombreCompleto; } // Getter necesario para el Menú
    public String getPassword() { return password; }
    public String getRol() { return rol; }
}