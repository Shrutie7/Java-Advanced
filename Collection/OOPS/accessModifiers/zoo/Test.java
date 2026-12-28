package Collection.OOPS.accessModifiers.zoo;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog("Bob");
        dog.makeSound();//Bark

        //SAME PACKAGE CAN ACCESS PROTECTED METHOD EVEN IF DOESNT EXTEND ANIMAL CLASS
        dog.changeSound("Woof"); // same package h even IF YEH Test class extend nhi krri Animal class ko still able to access protected method changeSound from here
        dog.setDogSound("Woof");
        dog.makeSound();
        dog.wagTail();
    }
}
