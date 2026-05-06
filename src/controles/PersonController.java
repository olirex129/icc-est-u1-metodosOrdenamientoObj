package controles;

import models.Person;

public class PersonController {

    //metodo de ordenamiento de arreglo de personas
    //metodo que ordena un arreglo de personas por (age) su edad

    public static void sortPersonByAge(Person[] personas){
        for(int i = 1 ; i < personas.length; i++){
            Person aux = personas[i];
            int j = i-1;
            while (j >= 0 && personas[j].getAge() > aux.getAge()) {
                personas[j+1]=personas[j];
                j--;
            }
            personas[j+1] = aux;
        }
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }
    public static void sortPersonByName(Person[] personas){
        for(int i = 1 ; i < personas.length; i++){
            Person aux = personas[i];
            int j = i-1;
            while (j >= 0 && personas[j].getName().compareTo(aux.getName())>0) {
                personas[j+1]=personas[j];
                j--;
            }
            personas[j+1] = aux;
        }
    }
    
}
// la minusculas valen mas que las mayusculas en codigo ASCCI
//O(n^2)!= o(n^2)