package Collection.OOPS.accessModifiers.test;

import Collection.OOPS.accessModifiers.school.Student;
import Collection.OOPS.accessModifiers.school.Utils;
import Collection.OOPS.accessModifiers.zoo.Dog;

public class Test {
    public static void main(String[] args) {
        Student student =  new Student();
        student.age = 12;
//        student.name="Ram"; //private access only accessible in Student class
        student.sayHello();

        Student.sayBye();//sayBye() static method can be directly called from class

        //to not create object of Utils class we make private constructor in Utils class and access only the static methods
        Utils.sayBye();
        Utils.sayHello();

        School.getInstance();
        //first time call hoga null hoga default value of object is null so instance me rakha jaiga school ka object
        // we can call constructor (new School()) kyuki private h accessible only within class pehli baar hi chalega bcoz instance null sinf tab hi constructor chlega fir null nhi hoga usme school ka object hoga
        //fir condition false hojaigi and agli har baar mein return hoga instance directly

//        School.getInstance();
//        School.getInstance();
//        School.getInstance();
//        School.getInstance();
//        School.getInstance();
//        School.getInstance();


        Dog dog = new Dog("Bob");
        dog.makeSound();

        dog.setDogSound("Woof");
        dog.makeSound();
        dog.wagTail();

        //BCOZ TEST CLASS EXTEND NHI KRRI ANIMAL CLASS KO DOG CLASS KRRI H SO changeSound() method can be access only in Dog class(child)
        // dog. changeSound ("Woof");//ERROR 'changeSound(java. Lang.String)' has protected access in 'Collection.O0PS.accessModifiers.zoo.Animal'
        // protected access means internally of child class dog we can use the changeSound() method not outside, public method hota toh use krskate
    }
}
