package Collection.MultiThreading;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

//ACTUAL USECASE OF CYCLIC BARRIER
//A COMPLEX SYSTEM WHERE MULTIPLE INDEPENDENT COMPONENTS/SUBSYSTEMS R THERE
//MATRIX MULTIPLICATION --> COMPLEX MATHS
public class CyclicBarrier28 {
    public static void main(String[] args) {
        int numberOfSystems = 4;

         CyclicBarrier cyclicBarrier = new CyclicBarrier(numberOfSystems, new Runnable() {
             @Override
             public void run() {
                 //which will execute the given barrier action when the barrier is tripped, performed by the last thread entering the barrier.
                 System.out.println("All subsystems are up and running, System startup complete"); // yeh tab chalegi jab 4 thread gate pe ajaenge chl jaenge pure main thread wait nhi krega
             }
         });


         Thread webServerThread = new Thread(new Subsystem("Web Server",2000,cyclicBarrier));
         Thread databaseThread = new Thread(new Subsystem("Database",4000,cyclicBarrier));
         Thread cacheThread = new Thread(new Subsystem("Cache",3000,cyclicBarrier));
         Thread messagingServiceThread = new Thread(new Subsystem("Messaging Service",3500,cyclicBarrier));

         webServerThread.start();
         databaseThread.start();
         cacheThread.start();
         messagingServiceThread.start();
    }
}

class Subsystem implements Runnable{
    private String name;

    private int initializationTime;

    private CyclicBarrier cyclicBarrier;

    public Subsystem(String name, int initializationTime, CyclicBarrier cyclicBarrier){
        this.name = name;
        this.initializationTime = initializationTime;
        this.cyclicBarrier = cyclicBarrier;
    }

    @Override
    public void run() {
        try {
            System.out.println(name+"initialization started ");
            Thread.sleep(initializationTime);
            System.out.println(name+"initialization complete. ");
            cyclicBarrier.await();
        }catch (InterruptedException | BrokenBarrierException e){
            e.printStackTrace();
        }
    }
}