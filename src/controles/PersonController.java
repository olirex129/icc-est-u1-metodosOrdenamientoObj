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

    public static void sortPersonByAvrNotas(Person[] personas){

        for(int i = 0 ; i < personas.length; i++){

            int index = i;

            for (int j = i+1 ; j < personas.length; j++) {
                //comparacion para actualizar el index
                //un if puede no tener las llaves y funciona igual 
                //pero solo si solo tienen detro algo en una sola linea
                if(personas[j].getPromedio()<personas[index].getPromedio())
                    index = j;
            }
            // preguntar si el index es diferente a i 
            // se cambiara la posicion de index a i e index es i

            if(index!= i){
                Person aux = personas[i];
                personas[i] = personas[index];
                personas[index] = aux;

            }
        }
        
    }

    // orden el objeto de personas por el valor de su nombre,
    // el valor del nombre sera la cantidad de letras
    // donde las vocales valen 5
    // y las consonates valen el valor de la edad
    // ejemplo 
    // juan 20              | ana 80 
    // 20 + 5 + 5 + 20 = 50 | 5 + 80 +5 = 90 
    public static void  sortPersonByNameValue(Person[] personas){

        for(int i = 0 ; i < personas.length; i++){

            int index = i;

            for (int j = i+1 ; j < personas.length; j++) {
                //comparacion para actualizar el index
                //un if puede no tener las llaves y funciona igual 
                //pero solo si solo tienen detro algo en una sola linea
                if(personas[j].getValorNombre()<personas[index].getValorNombre())
                    index = j;
            }
            // preguntar si el index es diferente a i 
            // se cambiara la posicion de index a i e index es i

            if(index!= i){
                Person aux = personas[i];
                personas[i] = personas[index];
                personas[index] = aux;

            }
        }

    }
    
}
// la minusculas valen mas que las mayusculas en codigo ASCCI
//O(n^2)!= o(n^2)