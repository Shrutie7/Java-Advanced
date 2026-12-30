package Collection.OOPS.accessModifiers.test;

//SINGLETON PATTERN - CAN ONLY MAKE 1 OBJECT OF THIS CLASS -> LAZY INITIALIZATION Null check tab Lagate hain jab object pehli baar call hone par banana ho - yani Lazy Initialization.
//LAZY INITIALIZATION - NOT THREAD SAFE

public class School {

    private static School instance; // class ke andr class ka hi reference leliye, static can be accessed from this class School not related to any object



    //private constructor
    private School(){

    }


    //ek object pure application me banana h uske liye make a public method static (no object to be created) returns School class ka instance
    public static School getInstance(){
        if (instance==null){
            instance = new School();
        }
        return instance;
    }
}
