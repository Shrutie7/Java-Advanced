package Collection.OOPS.coreJava;

import Collection.OOPS.animal.Animal;

//cat child of Animal parent
//inheritance allows 1 class to inherit properties and behavior from parent class reusability --> use extends
public class Cat extends Animal {
    String name;

    public void makeSound(){
        System.out.println("Meow!!");
    }
}
