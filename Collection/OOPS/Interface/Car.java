package Collection.OOPS.Interface;

//FINAL CLASS-> CLASS PE FINAL LAGA DIYA MEANS ISS CLASS KO KOI BHI class EXTEND NHI KRPAEGA -> cannot inherit from final class

public final class Car extends Vehicle {

    //FINAL VARIABLES
    //Limit on speed koi change nhi kr paega so iss constant ko Utils class mein banao
    //private static final double PI = 3.14159; //static kyuki uss class k obj ka part h final h taki koi change na kre restriction constant h
    //public static final double PI;
    //static{
    //     PI = 3.14159; // initialise ham static block me bhi krsakte h taki jab class load ho use mile yeh pi ki value only once krna yeh initialise
    //}

    private final int speedLimit = 200; //change kr hi nhi paenge aap iss field ko ab FINAL KEYWORD H // setter aiga hi nhi ****bcoz of FINAL KEYWORD H constant ban gya h

    private final int speedLimit1;//initialise inside constructor

    public Car() {
        speedLimit1 = 200; // initialise yaha krdiya h constructor mein
    }

    public int getSpeedLimit(){
        return speedLimit;
    }

    //override krri h abstract method of vehicle class ko
    @Override
    public void accelerate() {

    }

    @Override
    public void deaccelerate() {

    }

    //FINAL METHOD ISS METHOD KI DEFINITION AAP NHI BADAL PAENGE
    public final void airBags(){
        System.out.println("4 airbags");
    }
}

//FINAL VARIABLES - DOBARA INITIALSE NHI KRSAKTE
//FINAL METHOD -> USKO OVERRIDE NHI KRSAKTE
//FINAL CLASS -> USKO EXTEND NHI KRSAKTE


//FINAL CONSTRUCTOR - NHI HOSAKTA KYUKI CONSTRUCTOR CALL HOTA H WHEN AN INSTANCE OF CLASS IS INITIALISED FINAL PREVENT KRTA H OVERRIDING AND INHERITANCE
//CONSTRUCTOR INHERIT/OVERRIDE NHI HOTA H ISKA MATLAB NHI H FINAL BAANANE KA