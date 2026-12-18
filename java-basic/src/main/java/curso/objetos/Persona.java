package curso.objetos;


import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;


@Data
@Builder
public class Persona {

    private String nombre;
    private int edad;
    private Genero genero;
    private LocalDate fechaNacimiento;

    public Persona() {
    }

    public Persona(String nombre, int edad, Genero genero, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
    }


}
