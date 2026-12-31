package Collection.OOPS.coreJava;

import Collection.OOPS.vehicles.Cycle;

import java.util.ArrayList;
import java.util.List;

public class PackageAndClasses {
    public static void main(String[] args) {
        String str = "Shruti"; // String class in java.lang package // automatic import hojata h String class dikhta nhi h
        System.out.println(Math.PI);//Math class in java.lang package
        //import a class if they are same in 2 package at top

        Cat cat = new Cat();

        //classPath

        List<String> arr = new ArrayList<>();

        //naming convention is com.mainpackagename.subpackage.package

        //jo class public likhi h wahi file name hona chaiye

        Car car = new Car();
        Cycle cycle = new Cycle();
        //cannot access other classes which r not public across packages - package private h wo // cannot access MiniCycle here
        // put in inner class inside Public class


    }
}
