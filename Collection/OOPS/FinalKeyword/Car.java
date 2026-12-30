package Collection.OOPS.FinalKeyword;

import Collection.OOPS.vehicles.Vehicle;

public final class Car extends Vehicle {

    private final int speedLimit = 200; //change kr hi nhi paenge aap iss field ko ab FINAL KEYWORD H // setter aiga hi nhi ****bcoz of FINAL KEYWORD H constant ban gya h

    private final int speedLimit1;

    public Car() {
        speedLimit1 = 200; // initialise yaha krdiya h constructor mein
    }

    public int getSpeedLimit(){
        return speedLimit;
    }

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
