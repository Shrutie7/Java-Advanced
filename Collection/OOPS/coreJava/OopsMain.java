package Collection.OOPS.coreJava;
//oops, imperative(Line by line code), functional(function ko variable ke andr store kra sakte h)
//OOPS --> class & objects
//class --> blueprint
//object --> properties and behavior defined in blueprint

import Collection.OOPS.animal.Animal;
import Collection.OOPS.animal.Dog;

//4 principle of 00PS:
// encapsulation -- bundling of data & methods into a single unit(class) & data hiding -- to hide data using access modifier (private) set private field using getters & setters
// abstraction -- internal complexity is hide hiding implementation details
// inheritance -- 1 class to inherit properties and behavior from parent class reusability
// polymorphism --Subclass ke object can be treated as instance of super class, so you can assign subclass ke object ko to reference of super class

public class OopsMain {
    public static void main(String[] args) {

        //main method entry point
        Car car = new Car();
        car.setSpeed(40);
        car.accelerate(1);
        System.out.println(car.getSpeed());

        Cat cat = new Cat();//cat inherit properties & methods from parent Animal
        cat.name="billi";

        Animal dog = new Dog(); //object dog ka h but reference of parent Animal
        // Animal is super class(parent) and Dog is child class -- polymorphism
        // Subclass ke object can be treated as instance of super class, so you can assign subclass ke object ko to reference of super class

        dog.makeSound();//Woof! //bcoz obj is of Dog type even the reference of super Animal
    }
}
