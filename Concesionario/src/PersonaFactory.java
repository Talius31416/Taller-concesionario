import java.time.LocalDate;

public abstract class PersonaFactory {
    public abstract PersonaFactory crearPersona(String nombre, String ID, LocalDate fechaNacimiento);
}
