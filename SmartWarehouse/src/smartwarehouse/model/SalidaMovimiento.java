package smartwarehouse.model;

public class SalidaMovimiento extends Entidad {
    private int productoId; 
    private String productoNombre;
    private int cantidad; 
    private String motivo, fecha, usuario;
    private int stockAnterior, stockNuevo;

    public SalidaMovimiento(int id, int pId, String pN, int cant, String m, String f, String u, int sA, int sN) {
        super(id); 
        productoId = pId; productoNombre = pN; cantidad = cant; motivo = m; fecha = f; usuario = u; stockAnterior = sA; stockNuevo = sN;
    }

    public String getProductoNombre() { return productoNombre; }
    public int getCantidad() { return cantidad; }
    public String getMotivo() { return motivo; }
    public String getFecha() { return fecha; }
    public String getUsuario() { return usuario; }
    public int getStockAnterior() { return stockAnterior; }
    public int getStockNuevo() { return stockNuevo; }
}