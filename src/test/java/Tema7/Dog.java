package Tema7;

public class Dog {
    String name;
    int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void bark() {
        System.out.println("Caine " + name + " maraie");
    }

    public int getAgeInHumanYears() {
        return age * 7;
    }
}
