package Collection.OOPS.animal;

public class Animal {
    private String name;

    private int age;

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

    //parent class ka method override in cat child class and dog child class

    public void makeSound(){
        System.out.println("some sound");
    }

    public void eat(){
        System.out.println("This animal eats food");
    }

    public void sayHello(){
        System.out.println("...");
    }
}
