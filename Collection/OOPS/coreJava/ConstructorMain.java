package Collection.OOPS.coreJava;

//Constructor -> special method used to initialize an object
//method called when we create an object to set initial value
//same method name as class name --> default constructor --> sets default value of fields --> we dont write it --› takes no parameter
//parameterized constructor --> 1 or more params --> we write by owm
//no return type of constructor
//by default initial value of field is default we can overload just like method overloading

public class ConstructorMain {
    public static void main(String[] args) {

        Student student = new Student();//default constructor

        System.out.println(student.getAge());//0
        System.out.println(student.getName());//null
        System.out.println(student.getRollNo());//0

        Student student1 = new Student("Ram",1,10);
    }
}
