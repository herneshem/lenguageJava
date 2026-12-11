    package objects;

    import objects.Coche.Coche;
    import objects.armed.Person;

    public class App {
        public static void main(String[] args) {

            Person person = new Person();
            Coche coche1 = new Coche();


          coche1.setMarca("Rena");
          coche1.setPropietario(person);
          person.setName("mnn");


          System.out.println("marca " + coche1.getMarca());
            System.out.println("nombre propietario " + coche1.getPropietario());
            System.out.println("nombre propietario " + coche1.getPropietario().getName());
        }
    }
