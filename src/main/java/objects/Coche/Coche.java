package objects.Coche;

import objects.armed.Person;

public class Coche {
   private Person propietario;
   private String marca;


    public Coche() {
        this.propietario = propietario;
    }

    public Coche(Person propietario) {
        this.propietario = propietario;
    }

    public Person getPropietario() {
        return propietario;
    }

    public void setPropietario(Person propietario) {
        this.propietario = propietario;
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
