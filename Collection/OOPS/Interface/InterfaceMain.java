package Collection.OOPS.Interface;

import Collection.OOPS.Interface.devices.SmartPhone;

public class InterfaceMain {
    public static void main(String[] args) {

        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.eat();
        dog.sleep();
        System.out.println(Dog.MAX_AGE); // static constant yeh Dog(implementation class)mein bhi ajaiga
        System.out.println(Animal.MAX_AGE);//we can access static constant from Animal interface also

        Animal.info();
        dog.run(1,2);//default method can be accessed from child class dog only Animal.run() nhi hoga bcoz static method nhi h
        cat.run(4,5);//default method can be accessed from child class cat only Animal.run() nhi hoga bcoz static method nhi h

        SmartPhone smartPhone = new SmartPhone();

        smartPhone.powerOn();
        smartPhone.cameraPowerOn();
        smartPhone.phonePowerOn();
        smartPhone.call();
        smartPhone.clickPhoto();
        smartPhone.playMusic();


    }
}
//JAVA DONT SUPPORT MULTIPLE INHERITANCE // solution is interface can help to achieve MULTIPLE INHERITANCE



//class -> BLUEPRINT FOR MAKING AN OBJECT
// INTERFACE -> BLUEPRINT FOR CLASS
//interface -> onLy *****ABSTRACT METHOD & STATIC CONSTANTS & DEFAULT METHODS & STATIC METHODS ****(UNLIKE ABSTRACT CLASS JISME CONCRETE/REGULAR METHOD HOTE H DECLARATION & DEFINITION SAB H interface me no concrete methods
//INTERFACE USE --> MULTIPLE INHERITANCE & PURE ABSTRACTION ACHIEVE
//INTERFACE KA OBJECT NHI BANA SAKTE USKO JO class IMPLEMENT KREGA USKA BANA SAKTE H OBJECT
//INTERFACE KA KOI CONSTRUCTOR NHI HOTA H KYUKI KOI OBJECT NHI BANEGI ISS INTERFACE KI



//interface -> me methods are public abstract by default*****
//interface -> me fields are public static final by default*****
//classes will *implement* this interface, class will *extend* abstract class


//abstract class-> dhacha h ki aisi class honi chaiye jo usko extend kregi but abstract class mein regular/concrete methods bhi hosakte h and abstract methods bhi hosakte h


// interface vs abstract class
//1. abstract class has both concrete and abstract methods and also can have no abstract method at all, and can have normal fields but interface class has only public abstract method and public static final fields
//2. abstract class is extend by another class interface is implemented by another class
//3. one class can extend 1 abstract class one class can implement multiple interface
//3. abstract class can have protected constructor booz it has instance variables but interface has no constructor at all

//in JAVA 8
//interface can have default & static methods also

//STATIC METHODS WRITTEN IN INTERFACE CAN BE ACCESSED BY INTERFACE ONLY NOT BY IMPLEMENTATION CLASS (DOG/CAT)
//static methods written in interface don't have to be implemented by child class only the Public abstract methods (with no body) has to be implemented
// need of static methods is to tell functionality for complex business logic of what interface does
//Utils class ko(which has everything static fields & method interface bhi bana sakte hab iska koi object nhi bana sakta h

//DEFAULT METHOD
//agar instance class dog & cat ki khud ki definition likhni h then aap without body wala method banao public abstract methodName();
//but default method banane ka yehi faida h that implementation class isko hi inherit krlegi and isko access krainge by creating object of implementation class (DOG/CAT) YEH APNI KHUD KI DEFINITION/BODY NHI LIKH SAKTE H JO ANIMAL INTERFACE ME DEFAULT METHOD KI BODY ME H WAHI HOGA
//iss default method we can have this also

//SAY AN INTERFACE IS THERE WHICH IS IMPLEMENTED BY 100 CLASS & THERE IS 1 METHOD DEFAULT run h (so 100 jagah nhi implementation krne hogi wo aap default method kahi bhi use krsakte h un 100 class mein



//issue of multiple inheritance can be solved effectively bcoz 1 class can implement multiple interfaces (but 1 class cannot extend multiple classes)

//can main method be writen in interface? yes bcoz static method so can be written