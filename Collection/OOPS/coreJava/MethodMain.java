package Collection.OOPS.coreJava;

public class MethodMain {
    public static void main(String[] args) {
        int [] a = {1,2,3,4,5,6,7};
        System.out.println(sumOfArray(a));

        int[] b = {6,7,8,9,10};
        System.out.println(sumOfArray(b));


        String str = "   shruti   ";
        System.out.println(removeSpace(str));
        System.out.println(str);

        System.out.println(sum(3,7));
        System.out.println(sum(1,2,3));

        System.out.println(str.substring(1,4));

        System.out.println(sum1(1,2,3,4,5,6));
        System.out.println(sum1(1,2,4));

        int x = 10;
        System.out.println(multiplyBy10(x));
        System.out.println(x);


        Cat c = new Cat();
        c.name="bob";
        Cat cat = makeCatNameUpperCase(c);
        System.out.println(c.name);
        System.out.println(cat.name);


        System.out.println(isPrime(13));
        System.out.println(isPrime(7));
        System.out.println(isPrime(12));
    }

    public static int sumOfArray(int[] arr){
        int res = 0 ;
        for (int i = 0; i < arr.length; i++) {
            res+=arr[i];
        }
        return res;
    }

    private static String removeSpace(String str){
        return str.trim().toUpperCase();
    }

    //sum is method overloaded
    private static int sum(int a, int b){return a+b;}

    private static float sum(float a, float b){return a+b;}

    private static int sum(int a,int b , int c){return a+b+c;}

    private static int sum1(int ...a){
        int sum = 0;
        for(int i : a){
            sum+=i;
        }
        return sum;
    }

    public static int multiplyBy10(int x){return x*10;}

    public static Cat makeCatNameUpperCase(Cat cat){
        cat.name = cat.name.toUpperCase();
        return cat;
    }

    //isPrime
    public static boolean isPrime(int num){
        int count = 0 ;
        if(num<=1){
            return false;
        }
        for (int i = 0; i < num/2; i++) {
            if(num%i==0){
                count++;
            }
        }
        return count == 1;

    }
}
