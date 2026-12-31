package Collection.OOPS.WrapperClasses;

public class WrapperClassMain {
    public static void main(String[] args) {
        //8 primitive type in java int, float, double, long etc, java is not *pure* oop bcoz not everything is object in java
        int a = 1; //int se related method nhi h its primitive type h
        String str = "Shruti";
        //str is object of class String
        float f = 1.2f;//float is primitive type
        // List<int> arrlist = new ArrayList<>(); // primitive datatype int wont work on List use wrapper classes
        //Wrapper class -> primitive data type ko wrap krdengi

        int c = 1;
        Integer b = 1;//b jo h wo object h and ham methods use krsakte h Integer class ka//b stored in heap //b is reference variable/object
        boolean isAdult = true;
        Boolean isNotAdult = true; // wrapper class for primitve boolean //wraps a value of the primitive type boolean in an object.

        //here primitve type are stored in stack and object of wrapper class here b, isNotAdult is reference variable
        //Wrapper variable convert primitive type into objects

        Float fl = 1.2f;
        Double d = 1.2;
        Character ch = 'a';
        Byte bb = 1;
        Short sh = 2;
        Long ll = 123456l;

        //Java automatically converts primitive type to object called AUTOBOXING
        Integer num = Integer.valueOf(1); //Unnecessary boxing bcoz java does this behind the scenes //no need of this Integer.valueOf()

        //Unboxing automatically -> convert wrapper class object to int primitive type
        int num1 = num.intValue(); //Unnecessary unboxing directly write int num1 = num


        Integer n1 = 1;
        Integer n2 = 2;

        System.out.println(n1+n2);

        //Integer is a class and its object can hold null but primitive type int will not hold null it will hold O
        Integer n3 = null;
        int n4 = 0;

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.toBinaryString(10));
        System.out.println(Integer.min(1,5));
        String string = "123";
        Integer.valueOf(string);//convert string to integer

        //Limitation of primitive datatype -> in list we cant use primitive datatype



    }
}