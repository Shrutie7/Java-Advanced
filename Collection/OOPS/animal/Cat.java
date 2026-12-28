package Collection.OOPS.animal;

//cat child of Animal parent
//inheritance allows 1 class to inherit properties and behavior from parent class reusability --> use extends
public class Cat extends Animal{
    public void makeSound(){
        System.out.println("Meow!!");
    }
    @Override
    public void sayHello(){
        System.out.println("Meow");
    }
}
