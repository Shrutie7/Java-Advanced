package Collection.MultiThreading;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorFramework21 {
    public static void main(String[] args) {

        long startTime = System.currentTimeMillis(); // millisecond from 1 JAN 1970
        //Thread thread[] = new Thread[9];

        ExecutorService executor = Executors.newFixedThreadPool(3); //Executors utility class to make a fixed thread pool // returns ExecutorService
        // Executors.newSingleThreadExecutor();// only 1 thread wala executor aaiga
        // har ek thread 3 no lega bcoz 3 thread h 9 no h resources ke hisab se reuse krsakte h thread ko 3 krke aaiga

        for (int i = 1; i < 10; i++) {
            int finalI = 1;
            //instead of creating thread & starting thread manually & Joining
            // submit takes a runnable jo kam krana h isme dena
            executor.submit(() -> {
                System.out.println(factorial(finalI));//Variable used in Lambda expression should be final or effectively final (declared with final keyword & effectively final means value not reinitialized again)
            });
        }

        // executor. shutdownNow();//koi thread nhi chlega immediate band

        // will run indifintely so use shutdown future me pool chaiye use it or shutdown
        executor.shutdown();

        //after shutdown 1. ***** cannot submit a task throws exception*** 2.orderly shutdown start pura complete honese pehle previosuly submitted task ko complete hone ka wait krega
        //but below line will print pehle hi so main thread is not waiting at all ki executor ko shutdown hone ka
        //System.out.println("Total Time: " + (System.currentMillis()-startTime));

        // yeh above line tabhi chalana h jab sare thread complete hojaye so use awaitTermination taki pele na chale
        // awaitTermination--Blocks until all tasks have completed execution after a shutdown request, or the timeout occurs, or the current thread is interrupted, whichever happens first.

        try {
            executor.awaitTermination(100, TimeUnit.SECONDS); // wait krege 100s executor ka ki itne me hamara task hojaiga and then print krega otw throws exception
            } catch (InterruptedException e) {
            System.out.println(e);
        }

        //unlimited wait kraana - awaitTermination boolean value deta h true if this executor terminated and false if the timeout elapsed before termination
//        try {
//            while (!executor.awaitTermination(10, TimeUnit.MILLISECONDS)) {
//
//            }
//        }catch (InterruptedException e) {
//                System.out.println(e);
//        }


        System.out.println("Total Time: " + (System.currentTimeMillis()-startTime)); // more big size threadpool Less time it will take

        // not useful below better to use ExecutorService instead of Executor
        Executor executor1 = Executors.newFixedThreadPool(9);//this gives ExecutorService that is child class for Executor interface
        for (int i = 1; i < 10; i++) {
            int finalI = 1;
            executor1.execute(() -> {
                System.out.println(factorial(finalI));//Variable used in Lambda expression should be final or effectively final (declared with final keyword & effectively final means value not reinitialized again)
            });
        }

        // here above polymorphism using functionality of ExecutorService and variable of type Executor
    }

    private static long factorial(int num) {
        long result = 1;
        try {
            Thread.sleep(1000); // sleep thread to show that factorial is a heavy computation task and will take time 1s
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        return result;
    }
}

//ExecutorService(child interface of Executor(dhahcha h jiske upr ExecutorService build h)
//newFixedThreadPool
//newSingleThreadExecutor
//awaitTermination
//submit --> takes Runnable task / Callable task / Runnable task and result return krana(boz run() return type void) but return type is Future<?>
//shutdown
//isShutDown
//shutDownNow

//Executor
//execute --> takes Runnable task but return type is void

//ExecutorService Interface extends Executor interface that has method "execute" only (no submit no shutdown nothing)
//use ExecutorService only instead of Executor (not useful) bcoz ExecutorService extend krri Executor ko and more features provide krri and shutdown krpare h
