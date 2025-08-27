import java.util.ArrayList;

public class Concesionario {
    ArrayList<Venta> ventas;
    ArrayList<Carro> Carros;
    private String nombre;
    private String nit;
    private static Concesionario instance;
    private Concesionario(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        this.ventas = new ArrayList<>();
        this.Carros = new ArrayList<>();
    }
    public static Concesionario getInstance(String nombre, String nit) {
        if(instance == null){
            instance = new Concesionario(nombre, nit);
        }
        return instance;
    }
    public String registrarVehiculo(String placa, String modelo, String color){
        Carros.add(new Carro.Builder().placa(placa).color(color).modelo(modelo).build());
        return "Carro regitrado con exito";
    }
    public String
}
