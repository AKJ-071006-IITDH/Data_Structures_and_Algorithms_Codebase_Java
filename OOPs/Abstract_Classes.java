//on creating an object of any sub-class , first the constructor of
// the parent class is called followed by its children classes

public class Abstract_Classes
{
    public static void main(String args[])
    {
        Horse h = new Horse();
        h.eat();
        h.walk();

        Chicken c = new Chicken();
        c.eat();
        c.walk();
    }
}

abstract class Animal
{
    String color;
    Animal()
    {
        color = "brown";
    }
    void eat()
    {
        System.out.println("Eats...");
    }

    abstract void walk();
}

class Horse extends Animal
{
    void changeColor()
    {
        color = "dark brown";
    }
    void walk()
    {
        System.out.println("walks on 4 legs ...");
    }
}

class Chicken extends Animal
{
    void changeColor()
    {
        color = "Yellow";
    }
    void walk()
    {
        System.out.println("walks on 2 legs");
    }
}
