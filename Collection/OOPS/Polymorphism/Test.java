package Collection.OOPS.Polymorphism;

import Collection.OOPS.animal.Animal;
import Collection.OOPS.animal.Cat;
import Collection.OOPS.animal.Dog;

//polymorphism --> core concept in oop that allows methods to do different things based on the object it is acting upon even though the method name and its signature might be same
//poly - many, morphism - forms
//1. COMPILE TIME POLYMORPHISM--> method overLoading --> bcoz at compile time decision is made which method to call based on param
//2. Run Time --> method overriding(DYNAMIC METHOD DISPATCH) --> BY INHERITANCE --> Animal is parent and dog is child class we can write reference of parent class and assign it to object of child class -->
// Runtime me decide hora konsa method chalana h (dynamic method dispatch -> DYNAMICALLY decide hora konsa method chalana h runtime pe) -- also called UPCASTING

public class Test {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.sayHello();//...

        Dog dog = new Dog();
        dog.sayHello();//Woof!

        Cat cat = new Cat();
        cat.sayHello();//Meow

        Animal dog1 = new Dog();//Reference is of parent class and object is of child class //upcasting
        dog1.sayHello();//Woof! // bcoz of new keyword dynamically allocate hori memory for dog and object of dog created kept in dog of animal reference so subclass dog ka sayHello() method hi call hoga JVM ko pata h dog extends Animal
        //sayBye() //yaha call nhi hoga jo Dog class me Likha hua h jo methods Animal class ke andr h wahi call honge yaha only *****
        //dog1.sayBye(); // not possible reference is of parent Animal aur yeh method Animal class mein nhi h ********


        Animal cat1 = new Cat();//upcasting - reference of parent class is assigned to object of child class
        cat1.sayHello();//Meow



        double d = 2.34343434;
        int e = (int)d;
        System.out.println(e);//2

        Dog myDog = (Dog)dog;//Downcasting cast krre h to Dog type
    }
}
