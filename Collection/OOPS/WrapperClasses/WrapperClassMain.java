package Collection.OOPS.WrapperClasses;

public class WrapperClassMain {
    public static void main(String[] args) {


        int a = 1;
        String str = "Shruti";

        float f = 1.2f;

        int c = 1;
        Integer b = 1;
        boolean isAdult = true;
        Boolean isNotAdult = true;


        Float fl = 1.2f;
        Double d = 1.2;
        Character ch = 'a';
        Byte bb = 1;
        Short sh = 2;
        Long ll = 123456l;

        Integer num = Integer.valueOf(1);

        int num1 = num.intValue();


        Integer n1 = 1;
        Integer n2 = 2;

        System.out.println(n1+n2);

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