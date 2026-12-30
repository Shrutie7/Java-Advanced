package Collection.OOPS.coreJava;

//CAR KA BLUEPRINT
public class Car {
    //properties -- fields
    private String color;

    private String brand;

    private String model;

    private int year;

    private int speed;

    //behaviour -> method
    public void accelerate(int increment){speed+=increment;}

    public void brake(int decrement){
        speed-=decrement;
        if (speed<0){
            speed = 0 ;
        }
    }

    public String getColor(){
        return color;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
