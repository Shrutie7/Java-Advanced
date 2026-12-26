package Collection.MultiThreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFuture29 {
    public static void main(String[] args) {
        //CompletableFuture came in java 8 to handle asynchronous programming ,jo task apko run krana h async/ future mein)
        // ASYNCHROOUS PROGRAMMING (non blocking execution stop nhi hora main thread) --> MULTITHREADING USED TO ACHIEVE ASYNCHRONOUS BEHAVIOUR
        //1
        //2 --> BAHUT TIME LAG RAHA TO RUN SO MAIN WONT WAIT HERE YEH ALAG THREAD ME CHALE JAIGA AND MAIN MOVE HOJAIGA
        //3
        // // LINE BY LINE->SYNCHRONOUS


        //1. .supplyAsync() -->
        // Params: supplier - a function returning the value to be used to complete the returned CompletableFuture
        // Returns: the new CompletableFuture

        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker Thread");
            } catch (InterruptedException e) {

            }
            return "ok";
        });


        //yeh above DAEMON THREAD HAI BY DEFAULT (MAIN WAIT NHI KREGA ISKE COMPLETE HONE KE LIYE)
        // yeh above kaam chalega ek naye thread and main wait nhi krega for it to execute main chlega main thread me
        System.out.println("Main");

        //PROGRAM COMPLETE HOJAIGA MAIN PRINT KRKE WAIT NHI KREGA
        //FOR MAIN THREAD TO WAIT USE .get()

        //2. .get() -> result of computation

        String s = null;
        try{
            s = completableFuture.get();
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }catch (ExecutionException e){
            throw new RuntimeException(e);
        }

        System.out.println(s);
        System.out.println("Main complete");

        //3. .getNow(String ValueIfAbsent) --> Return the result if completed, else returns the given ValueIfAbsent, no exception here no need of try catch
        String s1 = null;
        s1 = completableFuture.getNow("nooooooooo"); // yeh print krdega nooooooooo bcoz yeh wait krega nhi 5s task upar get wala comment krdena test krte time

        System.out.println(s1);
        System.out.println("Main complete2");
    }
}
