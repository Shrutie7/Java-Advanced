package Collection.OOPS.accessModifiers.test;

public class School {
    private static School instance;

    //private constructor
    private School(){

    }

    public static School getInstance(){
        if (instance==null){
            instance = new School();
        }
        return instance;
    }
}
