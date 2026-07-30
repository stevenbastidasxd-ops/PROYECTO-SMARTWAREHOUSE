package smartwarehouse.model;

public class Proveedor extends Entidad {
    private String nombre, ruc, telefono, email, direccion;

    public Proveedor(int id, String n, String r, String t, String e, String d) {
        super(id); 
        nombre = n; ruc = r; telefono = t; email = e; direccion = d;
    }

    public String getNombre() { return nombre; }
    public String getRuc() { return ruc; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getDireccion() { return direccion; }
    
    @Override 
    public String toString() { 
        return nombre + " - " + ruc; 
    }
}