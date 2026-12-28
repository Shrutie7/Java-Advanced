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

        //
        Utils.sayBye();
        Utils.sayHello();

        School.getInstance();

        Dog dog = new Dog("Bob");
        dog.makeSound();

        dog.setDogSound("Woof");
        dog.makeSound();
        dog.wagTail();

    }
}
