package smartwarehouse.model;

public class EntradaMovimiento extends Entidad {
    private int productoId; 
    private String productoNombre;
    private int proveedorId; 
    private String proveedorNombre;
    private int cantidad; 
    private String fecha;
    private int stockAnterior, stockNuevo; 
    private String observaciones;

    public EntradaMovimiento(int id, int pId, String pN, int provId, String provN, int cant, String f, int sA, int sN, String obs) {
        super(id); 
        productoId = pId; productoNombre = pN; proveedorId = provId; proveedorNombre = provN;
        cantidad = cant; fecha = f; stockAnterior = sA; stockNuevo = sN; observaciones = obs;
    }

    public String getProductoNombre() { return productoNombre; }
    public String getProveedorNombre() { return proveedorNombre; }
    public int getCantidad() { return cantidad; }
    public String getFecha() { return fecha; }
    public int getStockAnterior() { return stockAnterior; }
    public int getStockNuevo() { return stockNuevo; }
    public String getObservaciones() { return observaciones; }
}