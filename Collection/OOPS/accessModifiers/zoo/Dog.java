package Collection.OOPS.accessModifiers.zoo;

public class Dog extends Animal{

    //bcoz there is no default constructor in Animal so Dog ko bhi apna constructor banana hoega
    // name bhejenge dog ka jab object banaenge and sound Bark hi nega always for dog
    public Dog(String name) {
        super(name, "Bark");
    }

    public void wagTail(){
        System.out.println(getName()+" is wagging its tail ");
    }

    private String getName(){
        return getClass().getSimpleName();
    }// getSimpleName() method class ka naam provide krta h

    public void setDogSound(String newSound){
        changeSound(newSound);// changeSound method directly call krsakte h
        // bcoz dog extend krra h animal, also protected h changeSound method in Animal class so accessible in child Dog class also
    }
}
