package Collection.OOPS.WrapperClasses;

public class Test {
    public static void main(String[] args) {

        Student student = new Student();//student is reference of an object
        student.id = 1;
        fun(student);//function me obj/student reference pass hora (address) means uski copy pas hori in new variable pass by value
        System.out.println(student.id);//1 // still has the old address wont change

        fun2(student);
        System.out.println(student.id);//2

        Integer b = 1;//b holds a reference to an Integer object representing 1.
        fun3(b);
        System.out.println(b);//1 //b still points to original integer 1.//Integer is immutable - you cant change the "1 object" to become "2". You can only point to a new object

        Integer c = 2;
        int x = 1;
        int y = 2;
        System.out.println(x==y);//false
        System.out.println(b==c);//false
        //bcoz b & c are object we can check quality using .equals() method
        System.out.println(b.equals(c));

    }
    private static void fun(Student s){
        Student student = new Student();
        student.id = 2;
        s = student;
    }
    private static void fun2(Student s){
        s.id = 2;
    }
    private static void fun3(Integer a){
        a = 2;
    }
}
class Student{

    public int id;
}