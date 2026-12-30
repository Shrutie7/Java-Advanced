package Collection.OOPS.animal;

import Collection.OOPS.MultipleInheritence.SmartPhone;
import Collection.OOPS.humans.Child;
import Collection.OOPS.humans.Parent;

//single inheritance, multilevel inheritance , hierarchical inheritance, Method Overriding
//this-> current instance (jis bhi object ki bat kre this se denote krte)
//super keyword referes to immediate parent can be used to invoke super class constructor ,methods or fields (fields shouldn't be private)
//super -> first statement in constructor(taki pehle parent ka constructor chale fir hamara) can be used in method also super.parentMethod (not necessarily has to be 1st statement in method body)
//super-> denote krta h parent class ko -> super()-parent class ka constructor call kra rhe h(no arg constructor chupa h) but this is hidden no need to call explicitly
//super -> parameterized constructor call kra sakte h of parent class

//@Override annotation method/field/class best practice to write this
//Java don't have multipleInheritance but has multilevel inheritance, hierarchical inheritance
//to solve problem of ambiguity of multipleInheritance java uses interface based approach
public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog();

        dog.setAge(2);
        dog.setName("Bob");
        dog.eat();
        dog.sayHello();

        Cat cat = new Cat();


        //new -> dynamic memory allocation in heap at Runtime, compile me yeh object create nhi hoga happens at runtime obj creation
        Child child = new Child(20,"Sam");//Grandparent constructor, parent constructor, child constructor // this.age = age yaha pe this child ka hi h uska hi instance create hora which is written in GrandParent class

        System.out.println(child.getAge());
        child.childMethod();
        child.setName("Ram");
        child.setAge(20);

        Parent parent = new Parent(40,"Ramesh");////Grandparent constructor, parent constructor
        parent.setName("Mukesh");
        parent.setAge(40);

        //when we create object of child and parent it will still call grandparent constructor bcoz they extend it and then parent ka constructor call hoga then last mein child constructor call hoga

        System.out.println(child.hasSuperPowers());

        child.childMethod();

        SmartPhone smartPhone = new SmartPhone();
        //smartPhone.powerOn(); //ambiguity doesnt know which powerOn method to call from camera/ phone/ musicPlayer hence java doesnt support multiple inheritance and solves this issue by interface based approach


    }
}
