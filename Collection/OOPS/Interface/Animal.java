package Collection.OOPS.Interface;

public interface Animal {

    //static constants

    public static final int MAX_AGE = 150; //public static final redundant h interface static constants

    //abstract methods
    public abstract void eat(); // public 'abstract' is redundant for interface methods


    void sleep();

    //in java 8 interface can have default & static methods also
    //bcoz interface ka object nhi banta h that's y method is static interface pe hi call karana h


    //without STATIC considers method as static and in interface abstract methods cannot have body so use static keyword to make static method
//    public void info(){
//        System.out.println("This is an Animal interface");
//    } -- NOT ALLOWED

    //Static method --> can be called only on this interface not from child class
    public static void info(){
        System.out.println("This is an Animal interface");
    }

    //default --> concrete method -> can be called from child class only (default keyword) cannot be called on this interface Animal.run() nhi hoga bcoz static method nhi h
    public default void run(int a, int b){
        this.eat();//jo bhi instance pe yeh method call hogi dog/cat wo this me aajaiga and wo method call hojaigi dog/cat ki
        System.out.println("Animal is running");
        System.out.println(a+b);
    }
}

//interface -> me methods are public abstract by default*****
//interface -> me fields are public static final by default****
//classes will *implement* this interface , class will *extend* abstract class