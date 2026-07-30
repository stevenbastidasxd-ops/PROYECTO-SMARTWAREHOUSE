package smartwarehouse.model;

public class Producto extends Entidad {
    private String nombre, categoria;
    private double precio;
    private int stockActual, stockMinimo, proveedorId;

    public Producto(int id, String n, String c, double p, int sA, int sM, int pId) {
        super(id); 
        nombre = n; categoria = c; precio = p; stockActual = sA; stockMinimo = sM; proveedorId = pId;
    }

    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStockActual() { return stockActual; }
    public void setStockActual(int s) { stockActual = s; }
    public int getStockMinimo() { return stockMinimo; }
    public int getProveedorId() { return proveedorId; }
    
    @Override 
    public String toString() { 
        return nombre + " (Stock: " + stockActual + ")"; 
    }
}