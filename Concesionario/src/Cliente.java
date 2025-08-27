import java.time.LocalDate;

public class Cliente extends PersonaFactory{
    private String nombre;
    private String ID;
    private LocalDate fechaNacimiento;
    private Cliente(String nombre, String ID, LocalDate fechaNacimiento){
        this.nombre = nombre;
        this.ID = ID;
        this.fechaNacimiento = fechaNacimiento;
    }
    public Cliente(){}

    @Override
    public PersonaFactory crearPersona(String nombre, String ID, LocalDate fechaNacimiento) {
        return new Cliente(nombre, ID, fechaNacimiento);
    }
}
