package Collection.OOPS.accessModifiers.school;

public class Student {
    private String name;
    public int age;

    //constructor private h but access is Limited here cannot create object student has private access
    //forcefully make sure krna ho ki Student class ka koi object na create krle
    // method are attached to object of class
    // STATIC method are attached to class koi method class se call knana h
    // class h jisme object create krne ka need h it has static method only so make a PRIVATE CONSTRUCTOR IN IT so that directly static method r called upon class --Student.sayBye()

//    private Student(){
//
//    }
    public void sayHello(){
        System.out.println("Hello..........");
    }

    public static void sayBye(){
        System.out.println("Bye.......");
    }
}
