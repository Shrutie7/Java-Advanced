package Collection.OOPS.coreJava;


import Collection.OOPS.animal.Animal;
import Collection.OOPS.animal.Dog;

public class OopsMain {
    public static void main(String[] args) {

        Car car = new Car();
        car.setSpeed(40);
        car.accelerate(1);
        System.out.println(car.getSpeed());

        Cat cat = new Cat();
        cat.name="billi";

        Animal dog = new Dog();


        dog.makeSound();
    }
}
