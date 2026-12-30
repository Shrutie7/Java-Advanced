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
