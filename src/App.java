import models.Person;
import controles.PersonController;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("Juan",25,new int[]{10,15,20}),
            new Person("Ana",19,new int[]{15,15,20}),
            new Person("Carlos",30,new int[]{10,10,10}),
            new Person("Maria",22,new int[]{20,15,20}),
            new Person("Diego",15,new int[]{20,10,20}),
        };
    

    for(Person person : personas){
        System.out.println(person);
    }

    System.out.println("/////////////////////////////");

    PersonController controlador = new PersonController();
    PersonController.sortPersonByAge(personas);

    for(Person person : personas){
        System.out.println(person);
    }

    System.out.println("/////////////////////////////");

    PersonController.sortPersonByName(personas);

    for(Person person : personas){
        System.out.println(person);
    }

    System.out.println( "////////////////////////////////");
    
    // metodo ordena las personas segun el promedio de sus notas con selecion

    PersonController.sortPersonByAvrNotas(personas);

    for (Person person : personas) {
        System.out.println(person);
    }

    System.out.println("/////////////////////////////////");

    PersonController.sortPersonByNameValue(personas);

    for (Person person : personas) {
        System.out.println(person);
        
    }

    
    
}
}