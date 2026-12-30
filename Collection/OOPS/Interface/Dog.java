package Collection.OOPS.Interface;

//Class 'Dog' must either be declared abstract or implement abstract method 'eat()' in Animal
public class Dog implements Animal{

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping ");
    }
}
