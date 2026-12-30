package Collection.OOPS.staticKeyword;

public class School {
    private static School school = new School();


    //private constructor

    private School(){
    }
    //ek hi instance return hogi har bar making sure ki ek hi object create ho
    public static School getInstance(){return school;}
}
