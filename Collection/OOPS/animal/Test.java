package Collection.OOPS.animal;

import Collection.OOPS.MultipleInheritence.SmartPhone;
import Collection.OOPS.humans.Child;
import Collection.OOPS.humans.Parent;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog();

        dog.setAge(2);
        dog.setName("Bob");
        dog.eat();
        dog.sayHello();

        Cat cat = new Cat();

        Child child = new Child(20,"Sam");

        System.out.println(child.getAge());
        child.childMethod();
        child.setName("Ram");
        child.setAge(20);

        Parent parent = new Parent(40,"Ramesh");
        parent.setName("Mukesh");
        parent.setAge(40);

        System.out.println(child.hasSuperPowers());

        child.childMethod();

        SmartPhone smartPhone = new SmartPhone();
        //smartPhone.powerOn(); //ambiguity doesnt know which powerOn method to call from camera/ phone/ musicPlayer hence java doesnt support multiple inheritance and solves this issue by interface based approach


    }
}
