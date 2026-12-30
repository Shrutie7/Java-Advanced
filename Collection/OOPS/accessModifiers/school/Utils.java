package Collection.OOPS.accessModifiers.school;

public class Utils {
    private Utils(){

    }
    public static void sayHello(){
        System.out.println("Hello..........");
    }
    public static void sayBye(){
        System.out.println("Bye...........");
    }
}

//constructor private h but access is limited here cannot create object Utils has private access
//forcefully make sure krna ho ki Student class ka koi object na create krle
// method are attached to object of class
//STATIC method are attached to class koi method class se call krana h

//1. usecase of private constructor :
//class h jisme object create krne ka need h it has static method only so make a PRIVATE CONSTRUCTOR IN IT so that directly static method r called upon class --Utils.sayBye();
// 2. singleton pattern : pure application me sirf ek hi object bana sake kisi ek class ka bs