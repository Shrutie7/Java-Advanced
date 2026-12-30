package Collection.OOPS.Interface;

public class Car extends Vehicle{

    private final int speedLimit = 200;

    private final int speedLimit1;

    public Car(){
        speedLimit1 = 200;
    }

    public int getSpeedLimit() {
        return speedLimit;
    }

    @Override
    public void accelerate() {

    }

    @Override
    public void deaccelerate() {

    }

    public final void airBags(){
        System.out.println("4 airbags");
    }
}
