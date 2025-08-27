import java.time.LocalDate;

public class Vendedor extends PersonaFactory{
    private String nombre;
    private int ID;
    private LocalDate fechaNacimiento;
    private Vendedor(String nombre, int ID, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.ID = ID;
        this.fechaNacimiento = fechaNacimiento;
    }
    public Vendedor(){}
    @Override
    public PersonaFactory crearPersona(String nombre, String ID, LocalDate fechaNacimiento) {
        return new Vendedor(nombre, ID, fechaNacimiento);
    }
    public static String crearVenta(String nombreVendedor, String idCliente, LocalDate fechaVenta, float PrecioVenta){
        return new  Venta(nombreVendedor, idCliente, fechaVenta, PrecioVenta).toString();
    }
}
