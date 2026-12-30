package Collection.OOPS.abstraction;

public abstract class Animal {

    private int age;

    private String name;

    //constructor visiblity protected because called in child class only iss abstract class ka khud ka object nhi banega kahi bhi
    protected Animal(){

    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    //koi method likhni h but uski definition nhi deni h use abstract keyword********//Like Animal class ka sayHello() method kuch nhi krta h Animal class ko jo classinherit krti h wo usko override krke apni definition deti h
    //public void sayHello(); //error missing method body or declare abstract -->

    //ABSTRACT METHOD
    public abstract void sayHello();

    abstract void sayBye(); // WITHOUT PUBLIC THIS METHOD IS PACKAGE PRIVATE CANNOT BE ACCESSED IN ANOTHER PACKAGE MAKE IT PROTECTED BCOZ IT WONT IMPLEMENT ALSO THIS METHOD USING @Override
    // so make abstract class only that extends this class (implement method nhi hoga) // useless to give private bcoz can be accessed only in this class so no other class can override
    // protected -> access within same package / override in another package

    //CONCRETE METHOD
    public void sleep(){
        System.out.println("zzz........");
    } //declaration + definition of method
}



//SUMMARY......................................................
//METHOD W/O DEFINITION - ABSTRACT METHOD USE ABSTRACT KEYWORD BETWEEN ACCESS MODIFIER AND RETURN TYPE
//ABSTRACT METHOD ALWAYS WRITTEN IN ABSTRACT CLASS ONLY
//METHODS WITH DEFINITION IS CALLED CONCRETE METHODS
//ABSTRACT CLASS CAN HAVE BOTH CONCRETE AND ABSTRACT METHODS ALSO IT CAN ALSO HAVE NO ABSTRACT METHOD AT ALL BUT OTHER WAY ROUND IS NOT POSSIBLE
//IF A CLASS EXTENDS A ABSTRACT CLASS EITHER MAKE THE CHILD CLASS ALSO ABSTRACT OR IMPLEMENT ABSTRACT METHODS using @Override

//CANNOT CREATE OBJECT OF ABSTRACT CLASS, ANIMAL IS ABSTRACT CANNOT BE INSTANTIATED

//public hata denge to access hoga only in package so package private ********by default koi keyword nhi to package private h
//  private - same class mein access only

//ABSTRACT CLASSES SHOULD NOT HAVE PUBLIC CONSTRUCTORS. CONSTRUCTORS OF ABSTRACT CLASSES CAN ONLY BE CALLED IN CONSTRUCTORS OF THEIR SUBCLASSES SO THERE IS NO POINT IN MAKING THEM PUBLIC
// THE PROTECTED MODIFIER SHOULD BE ENOUGH IN ABSTRACT CLASSES CONSTRUCTORS

//protected field/method should be accessed only by child classes that extends the parent class