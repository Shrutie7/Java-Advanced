package Collection.OOPS.humans;

public class GrandParent {
    private String name;

    private int age;

    private boolean hasSuperPowers;

    public GrandParent(int age,String name){
        this.age = age;
        this.name = name;
        hasSuperPowers = true;
        System.out.println("Grandparent constructor called");
    }

    public boolean hasSuperPowers() {
        return hasSuperPowers;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
