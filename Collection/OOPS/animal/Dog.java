package Collection.OOPS.animal;

public class Dog extends Animal{
    //inheritance -> dog inherits properties & methods from its parent class Animal using extends keyword

    public void makeSound(){
        System.out.println("Woof!");
    }

    //Animal class mein bhi same method sayHello() and Dog class mein bhi
    //Override krdiya h sayHello() ko
    //METHOD OVERRIDING can use annotation @Override information of method/field/class

    @Override
    public void sayHello(){
        System.out.println("Woof!");
    }
    public void sayBye(){
        System.out.println("Bye!");
    }


}
