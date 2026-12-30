package Collection.OOPS.coreJava;

public class ConstructorMain {
    public static void main(String[] args) {

        Student student = new Student();//default constructor

        System.out.println(student.getAge());//0
        System.out.println(student.getName());//null
        System.out.println(student.getRollNo());//0

        Student student1 = new Student("Ram",1,10);
    }
}
