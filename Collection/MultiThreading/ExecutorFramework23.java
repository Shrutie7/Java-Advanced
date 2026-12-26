package Collection.MultiThreading;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class ExecutorFramework23 {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor(); // 1 thread ka


        Future<Integer> future1 = executorService.submit(() -> 42);//future ke andr integer rkha h // submit ka wo method call hora jaha pe callable h bocz 42 return kra rhe h
        Future<String> future = executorService.submit(() -> System.out.println("Hello"), "success");//Runnable, String jo return krna h runnable run method returns void
        try{
            System.out.println(future.get());
        }catch (InterruptedException e){
            throw  new RuntimeException(e);
        }catch (ExecutionException e){
            throw new RuntimeException(e);
        }
        executorService.shutdown();


        ExecutorService executorService1 = Executors.newFixedThreadPool(2);
        Future<Integer> submit = executorService1.submit(() -> 1 + 2); // add done by one of 2 threads not by main thread
        Integer i = null; // with .get() main thread will also wait
        try{
            i = submit.get();
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }catch (ExecutionException e){
            throw new RuntimeException(e);
        }
        System.out.println("sum is "+i);




        Callable<Integer> callable1 = () ->{
            Thread.sleep(1000);
            System.out.println("Task1");
            return 1;
        };

        Callable<Integer> callable2 = () ->{
            Thread.sleep(1000);
            System.out.println("Task2");
            return 2;
        };

        Callable<Integer> callable3 = () ->{
            Thread.sleep(1000);
            System.out.println("Task3");
            return 3;
        };

        List<Callable<Integer>> list = Arrays.asList(callable1,callable2,callable3);

        List<Future<Integer>> futures = null;
        try{
            futures = executorService1.invokeAll(list);
        }catch(InterruptedException e){
            throw new RuntimeException(e);
        }

        List<Future<Integer>> futures2 = null; // wait for 1s until that bcoz the thread pool has 2 threads 1 will do Task2 and 1 will do Task1 , would sleep also for 1000ms 7 execute but invokeAll wont have time for Task3 bcoz dono ek sath chle h 1s me 2 Task hue teesra ko time nhi mila
        try{
            futures2 = executorService1.invokeAll(list,1,TimeUnit.SECONDS);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }

        try{
            Integer i1 = executorService1.invokeAny(list); // invokeAny() gives directly integer doesnt give future
            System.out.println("result: "+i1);//jo task sabse pehle khtm hoga wo aiga
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }catch (ExecutionException e){
            throw new RuntimeException(e);
        }
        //loop on futures

        for(Future<Integer> f : futures){
            try{
                System.out.println(f.get());
            }catch(InterruptedException e){
                throw new RuntimeException(e);
            }catch(ExecutionException e){
                throw new RuntimeException(e);
            }
        }

        for(Future<Integer> f : futures2){
            try{
                System.out.println(f.get());
            }catch(CancellationException e){
            }catch(InterruptedException e){
            }catch (ExecutionException e){
            }
        }
        executorService1.shutdown();
        try{
            Thread.sleep(100);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }

        System.out.println(executorService1.isTerminated());// return false bcoz happens immediately so sleep thread then give true(jab sare kaam hojaige shutdown hone k badh)
    }
}
//.submit(runnable)
//.submit(callable)
//.submit(runnable, return(result in future return kra sakte bcoz runnable kuch return nhi krta))
//.shutdown ()
//.shutdownNow()
//.isShutdown()
//.awaitTermination()
//.isterminated()

//.invokeAll(list) --> Executes the given tasks, returning a list of Futures holding their status and results when all complete. --> takes in a collection(list) --> ek sath sare callable lesakta h executor service w this method
// collection of task lera and ek sath unko execute krwara hai
//invokeAll() block krdeta h main thread ko taki sare task complete hojave

//.invokeAll(list, timeOut, Timeunit) --> with timeout in that particular time wtv tasks r not done will be left out

//.invokeAny(Callable) - Executes the given tasks, returning the result (result directly return future return nhi krega) of one that has completed successfully (i.e., without throwing an exception), if any do.(jo task complete nhi hui wo cancel)
// returns the Object not the future

//.invokeAny(Callable, timeOut, TimeUnit)

