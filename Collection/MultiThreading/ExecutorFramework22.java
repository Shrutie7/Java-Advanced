package Collection.MultiThreading;

import java.util.concurrent.*;

public class ExecutorFramework22 {
    public static void main(String[] args) throws ExecutionException,InterruptedException {
        //submit --> takes Runnable task but return type is Future<?> -- can wait for computation/get/successful hua nhi hua jo Lambda expression me likh h
        ExecutorService executorService = Executors.newSingleThreadExecutor(); // 1 Thread ka

        Future<Integer> future = executorService.submit(() -> 42);// future ke andr integer rkha h // submit ka wo method call hora jaha pe callable h bcoz 42 return kra rhe h
        System.out.println(future.get());//add signature for exception//get method wait krega jab submit me jo Likha h wo execute hojaiga. Waits if necessary for the computation to complete, and then retrieves its result

        Future<?> future2 = executorService.submit(() -> System.out.println("Hello")); //submit ka wo method call hora jaha pe runnable h kuch return nhi krana


        //isDone() is a non-blocking snapshot - it tells you "done right now?".
        // isDone() is checked immediately after submit(), and the task hasn't finished yet because execution is asynchronous.
        // It does not wait. So for instant tasks, it becomes a race condition. so use .get()
        future2.get();// wait for runnable to finish and place .isDone() after .get()

        if (future.isDone()){//Returns true if this task completed
            System.out.println("Task completed");
        }

        //Runnable runnable = () ->"Hello"; // throws error bcoz returns string but run method returns void

        Callable<String> callable =()->"Hello"; // So use Callable instead of runnable bcoz Callable call() method returns V(anything)

        Future<String> future3 = executorService.submit(callable);
        System.out.println(future3.get()); //Hello

        executorService.shutdown();

    }
}
//diff bw Runnable & Callable
//both functional interface with 1 abstract method
//Runnable -> kuch return nhi krana h --> run() --> method signature dont throw exception use try catch only
//Callable - kuch return krwana h --> call() --> method signature throws Exception

//submit future return krta h jisse hm kra skte h task jo ham krate

class Runnable1 implements Runnable{
    @Override
    public void run() {
        try{
            Thread.sleep(1000); // try catch hi lagana padega bcoz run method ki definition me hi throws exception nhi h
        }catch(InterruptedException e){
            throw new RuntimeException(e);
        }
    }
}

class Callable1 implements Callable{
    @Override
    public Object call() throws Exception {
        Thread.sleep(1000);
        return null;
    }
}