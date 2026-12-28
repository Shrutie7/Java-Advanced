package Collection.OOPS.abstraction;

public abstract class Animal {

    private int age;

    private String name;

    //constructor visiblity protected because called in child class only iss abstract class ka khud ka object nhi banega kahi bhi
    protected Animal(){

    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //ABSTRACT METHOD
    public abstract void sayHello();

    abstract void sayBye();

    //CONCRETE METHOD
    public void sleep(){
        System.out.println("zzz........");
    }
}
