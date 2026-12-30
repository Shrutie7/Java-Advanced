package Collection.OOPS.coreJava;

//callstack --> tracks method call life --> recursion stores in call stack

//jo kam iterative approach se krsakte wo recursion se bhi krsakte h
public class RecursionMain {
    public static void main(String[] args) {
        //jab koi method apne aap ko call krta h called recursion
        System.out.println(factorial(5));
        //5! = 5.4.3.2.1
        //5! = 5*4! ==> n*(n-1)

        //5 = 5+4+3+2+1
        //5 = 5+sum(4)
        System.out.println();
    }


    //factorial
    public static int factorial(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    //sum of n natural no
    public static int sumOfNaturalNumbers(int n){
        if(n==1){
            return 1;
        }
        return n*sumOfNaturalNumbers(n-1);
    }

}