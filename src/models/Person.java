package models;

public class Person {
    //ordenamiento de objetos en base a sus atributos
    private String name;
    private int age;

    public Person(String name, int edad) {
        this.name = name;
        this.age = edad;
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
        return "Person [name=" + name + ", edad=" + age + "]";
    }    
}
