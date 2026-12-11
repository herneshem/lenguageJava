package objects.armed;

public class Person {

    private String name;
    String surname;

    public Person() {
         name= "juanito";
        System.out.println("hello " + name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
