import java.time.LocalDate;

public record Venta(String nombreVendedor, String idCliente, LocalDate fechaVenta, float precioVenta) {
    @Override
    public String toString() {
        return "Vendedor: "+nombreVendedor+"\nID cliente: "+idCliente+"\nFecha: "+fechaVenta+"\nPrecio: "+precioVenta+"\n";
    }
}
