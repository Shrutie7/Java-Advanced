package Collection.OOPS.coreJava;

public class MethodMain {
    //String[] args called as command line arguments given in main method can be written as String... args variable args we can pass args and print them also
    public static void main(String[] args) {
        //System.out.println(args[0]);//can give this in edit configuration in program arguments JVM CONVERTS TO array of string space seperated ko

        //method syntax --> accessModifier returnType methodName(parameters) {//method body}
        // signature -->name+parameter list --> signature doesn't include return type or access modifier
        // methodOverloading --> same method name same return type but different parameters (in count/ in dataType) -- signature different hona chaiye
        // any method which is static should also have methods in it which are static here main is static method so calling only methods in it which are static
        int [] a = {1,2,3,4,5,6,7};
        System.out.println(sumOfArray(a));

        int[] b = {6,7,8,9,10};
        System.out.println(sumOfArray(b));


        String str = "   shruti   ";
        System.out.println(removeSpace(str));// isme bhi copy hi pass hui h str ki
        System.out.println(str);// string is immutable so we get shruti only

        System.out.println(sum(3,7));
        System.out.println(sum(1,2,3));
        //subString, replace is overloaded single char/ charseguence is string only (interface and String implements it)
        System.out.println(str.substring(1,4));

        System.out.println(sum1(1,2,3,4,5,6));
        System.out.println(sum1(1,2,4));

        int x = 10;
        System.out.println(multiplyBy10(x)); // iss x me 10 nhi pass hota hai x ki copy pass hoti h
        System.out.println(x); //  stays 10 only won't get modified


        Cat c = new Cat();// c is reference of memory loc
        c.name="bob";
        Cat cat = makeCatNameUpperCase(c);// isme copy nhi jati h isme directly same c jari and c and cat dono same ko point krre //BOB // memory loc same of c and cat
        System.out.println(c.name);// BOB
        System.out.println(cat.name);// BOB memory loc me cat ek hi h unlike int and String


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

    //based on no of param we are remaking sum function better to pass in param treats as array ...a called variable args

    private static int sum1(int ...a){ // -> means multiple int asakte h comma seperated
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
