package Collection.OOPS.abstraction;

//hiding internal details --> Abstraction
public class AbstractionMain {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sayHello();
        Animal dog1 = new Dog(); //abstract class Animal parent ka reference le sakte h and assign to child ka instance
        dog1.sayHello();
        //Animal animal = new Animal();//BCOZ ABSTRACT CLASS CANNOT CREATE OBJECT OF ANIMAL, ABSTRACT CLASS CAN ONLY GIVE REFERENCE AS PARENT BCOZ IMPLEMENTATION IS OF CHILD CLASS DOG
        // SO DON'T CREATE PARENT KA OBJECT SO MAKE IT ABSTRACT AND CREATE CHILD CLASS OF ANIMAL AND GIVE METHOD DEFINITION THERE
    }
}
