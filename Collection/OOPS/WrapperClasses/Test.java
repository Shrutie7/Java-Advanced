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
        System.out.println(b.equals(c));//false

    }
    private static void fun(Student s){//s pointing to same reference same address of same student
        Student student = new Student();//new student banaya h in new memory loc and uski id = 2
        student.id = 2;
        s = student;//student reference is put into s reference so s is pointing to different student but jo student h in line 8 is pointing to old student only so student.id = 1 only wont change
    }
    private static void fun2(Student s){// s pointing to same reference same address of same student
        s.id = 2; // yaha object change hora h // fun me variable jisko point krra wahi change krdiya but obj change nhi hora the yahe pe object hi change hogya
    }
    private static void fun3(Integer a){//a me b ka reference point krra
        a = 2;//a me dal diya dusra reference but b toh ab bhi 1 ko point krra //a gets a copy of that reference.
        //a = 2 makes a point to a different Integer object (representing 2).
    }
}
class Student{

    public int id;
}

//Java is always pass-by-value, but the "value" can be a reference (address) to an object.
// So sometimes you end up changing the object, and sometimes you only change the local reference variable.
// Integer is immutable - you can't change the "1 object" to become "2". You can only point to a new object.