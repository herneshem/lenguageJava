package curso;

import curso.objetos.Genero;
import curso.objetos.Persona;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {

        Persona p1 = new Persona();
        Persona p2 = new Persona("Maria", 30, Genero.FEMENINO, LocalDate.of(1993, 5, 15));
        p1.setNombre("Juanito");

        var newper = Persona.builder()
                .nombre("Pedro")
                .fechaNacimiento(LocalDate.of(1998, 3, 10))
                .build();

        System.out.println("son: " +p1.getNombre() + " " + p2);
        System.out.println("Pedro: " + newper.getNombre());

    }
}
