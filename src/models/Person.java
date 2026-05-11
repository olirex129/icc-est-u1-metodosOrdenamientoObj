package models;

public class Person {
    //ordenamiento de objetos en base a sus atributos
    private String name;
    private int age;

    private int[] notas;

    public Person(String name, int edad, int[] notas) {
        this.name = name;
        this.age = edad;
        this.notas = notas;
    }
    

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int edad) {
        this.age = edad;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", edad=" + age + ", proemdio = " + getPromedio() + ", valorNombre = "+ getValorNombre() + " ]";
    }


    public int[] getNotas() {
        return notas;
    }

    public void setNotas(int[] notas) {
        this.notas = notas;
    }    

    // atributos calculados 

    public int getPromedio(){
        //calcular el promedio 
        //(sumo todas las notas)/ cantidad de notas
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        suma /= notas.length;

        return suma;
    }

    public int getValorNombre(){
        int valorNombre = 0;
        for (int i = 0; i < name.length(); i++) {
            char letra = name.toLowerCase().charAt(i);
            if(letra == 'a'  || letra == 'e' || letra == 'i' || letra == 'o' ||  letra == 'u')
                valorNombre += 5;
            else
                valorNombre += age;
            
            
        }  
        return valorNombre;
    }
}
