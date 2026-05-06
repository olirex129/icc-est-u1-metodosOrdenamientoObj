import models.Person;
import controles.PersonController;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("Juan",25),
            new Person("Ana",19),
            new Person("Carlos",30),
            new Person("Maria",22),
            new Person("Diego",15),
        };
    

    for(Person person : personas){
        System.out.println(person);
    }

    PersonController controlador = new PersonController();
    PersonController.sortPersonByAge(personas);

    for(Person person : personas){
        System.out.println(person);
    }

    PersonController.sortPersonByName(personas);

    for(Person person : personas){
        System.out.println(person);
    }    
}
}