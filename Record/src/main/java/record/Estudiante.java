package record;

import java.time.LocalDate;
import java.util.Locale;

public record Estudiante(
        String nombre,
        String apellido,
        String apellido2,
        Genero genero,
        int totalAsignatura,
        LocalDate fechaNacimiento,
        LocalDate fechaIngreso,
        Facultad facultad
) {

}
