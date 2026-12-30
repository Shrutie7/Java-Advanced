package Collection.OOPS.coreJava;


public class StudentEncapsulation {
    public static void main(String[] args) {

        String name;//local variable ek method ke andr (here main)

        Student student = new Student();
        //encapsulation -> data hiding directly set/get nhi krpaoge use method like getters and setters

//        student.name="Ram";
//        student.rollNo = 21;
//        student.age = 11;
        //u cant set private variables like this use methods

        student.setAge(21);//yaha this jo tha wo student instance h
    }

}

class Student{
    //properties/fields/instance variable & behaviour
    // har variable ko private rkhte h class mei so make getter and setter

    private String name;

    private int rollNo;

    private int age;

    //default constructor ko overload kra rhe h overloaded constructor
    public Student(){
        this.age=10;
    }

    //parameterized constructor
    public Student(String name, int rollNo, int age){
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }

    //parameter change krdiya

    public Student(String name){this.name=name;}

    public void setAge(int age) {
        if(age<0){
            System.out.println("Invalid age");
        }
        else{
            this.age = age; //this means jis bhi object pe call hoga setAge method us instance ki baat
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getAge() {
        return age;
    }
}
