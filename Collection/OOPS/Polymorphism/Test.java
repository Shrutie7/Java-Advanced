package Collection.OOPS.Polymorphism;

import Collection.OOPS.animal.Animal;
import Collection.OOPS.animal.Cat;
import Collection.OOPS.animal.Dog;

public class Test {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.sayHello();//...

        Dog dog = new Dog();
        dog.sayHello();//Woof!

        Cat cat = new Cat();
        cat.sayHello();//Meow

        Animal dog1 = new Dog();
        dog1.sayHello();//Woof!
        //sayBye()
        //dog1.sayBye();


        Animal cat1 = new Cat();//upcasting - reference of parent class is assigned to object of child class
        cat1.sayHello();//Meow



        double d = 2.34343434;
        int e = (int)d;
        System.out.println(e);//2

        Dog myDog = (Dog)dog;//Downcasting cast krre h to Dog type
    }
}
