package Collection.OOPS.staticKeyword;

//psvm -> Static hota h so that JVM CAN CALL THIS w/o creating any object of StaticMain this class
public class StaticMain {
    public static void main(String[] args) {

        //Student // nhi krpaenge access fields/methods -> iska object bana ke access kr sakte h

        Student student1 = new Student();//iss Student class object ko bana ke access krpare h fields/methods
        Student student2 = new Student();
        Student student3 = new Student();
        Student student4 = new Student();
        Student student5 = new Student();
        System.out.println(Student.count);//5 access count static field directly on class Student(not on instance/object of class) //sare obj share krre h count ko common prop

        //static nhi declare krenge count toh object of Student class pe call krna hoga and value will always come 1 of count har ek instance ki copy h

        Student.getCount();//static method call //pehle hi static block chal jaiga the moment class loads

        //sum(1,2); //Non-static method 'sum(int,int)' cannot be referenced from a static class //access tabhi krpaoge jab aap StaticMain ka object banaoge
        StaticMain staticMain = new StaticMain();
        staticMain.sum(1,2); // can call this non static method by only creating object of this class
        //or make the sum method static

        int c = sum1(1,2);
        System.out.println(c);

        System.out.println(Utils.max(1,22));
        System.out.println(Utils.min(1,25));

        System.out.println(Utils.trimAndUpperCase(" hgfyfytfytfyt hgyhsdchdvchs"));

        School.getInstance();// kitni baar krlo har baar ek hi instance return hoga new School() jaise hi Scjool load hogi static member intialise ho
    }

    public int sum(int a,int b) {
        return a+b;
    }
    public static int sum1(int a, int b){
        return a+b;
    }

}


//static -> class se attach  -> members, methods, block


