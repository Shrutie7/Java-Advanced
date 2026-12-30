package Collection.OOPS.accessModifiers.zoo;

public class Animal {
    private String name;

    protected String sound;

    public Animal(String name, String sound){
        this.name = name;
        this.sound = sound;
    }

    public void makeSound(){
        System.out.println(name+" makes sound "+sound);
    }

    //changeSound() method is protected so only that class which extends Animal class can call this method
    // dog.changeSound("Woof") --> BUT YEH METHOD CANNOT BE DIRECTLY ACCESSED BY CHILD CLASS KA OBJECT DOG GIVES ERROR changeSound(java.lang.String)' has protected access in 'Collection.OOPS.accessModifiers.zoo.Animal'
    // BCOZ TEST CLASS EXTEND NHI KRRI ANIMAL CLASS KO DOG CLASS KRRI H SO changeSound() method can be access only in Dog class

    protected void changeSound(String newSound){this.sound = newSound;}
    //protected means directly access nhi krpaenge from Test class only from class which extends this class
}
