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


//The static keyword in java is used for memory management primarily
//it can be applied to variable/method/blocks/nested classes
//THE MAIN CONCEPT BEHIND STATIC IS THAT IT BELONGS TO THE CLASS RATHER THAN INSTANCES OF THE CLASS

//STATIC METHOD CANNOT USE NON STATIC DATA MEMBER (WO OBJECT KA PART H) OR CALL NON STATIC METHOD DIRECTLY
//public static void getCount(){
//      System.out.printIn("Total students: "+count);
//    //System.out.println(age);//Non-static field 'age' cannot be referenced from a static context
//   }

//THIS AND SUPER KEYWORD CANNOT BE USED IN STATIC CONTEXT BECAUSE THIS (CURRENT) AND SUPER (PARENT) OBJECT KO HI REFER KRTE H
//BEFORE ANY INSTANCE IS CREATED STATIC VARIABLE INITIALISE HOJATE H SO WHETHER U CREATE OBJECT OR NOT STATIC VARIABLE INITIALISE HOJATE H class load hote hi ******

//STATIC BLOCK -> WHICH EXECUTES WHEN CLASS LOADS IN MEMORY jaise hi ham Student.getCount() bhi sirf krenge Hello print hojaiga coming from static block pehle hi
//static{
// sout ("Hello")
//}
//usecase: performing initialisation one time setup tasks krna ho /koi logic perform kena ho initially hi

//static ka use ham UTILITY CLASSES mein krte h jisme sare methods honge fisko ham class se call kra Lenge w/o creating object (constants ke Liye)

//also used in case of Singleton design pattern eager way & lazy way
