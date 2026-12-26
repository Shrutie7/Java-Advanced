package Collection.MultiThreading;

import java.util.concurrent.*;

public class CompletableFuture30 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch (Exception e) {

            }
            return "ok";
        });

        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch (Exception e) {

            }
            return "ok";
        });

        //. allof() --> Returns a new CompletableFuture that is completed when all of the given CompletableFutures complete.
        //If any of the given CompletableFutures complete exceptionally, Then the returned CompletableFuture also does so, with a CompletableException holding this exception as its cause

        CompletableFuture<Void> f = CompletableFuture.allOf(f1, f2);// Void bcoz individual task ka result nhi rkhta h bs indicate krta future jo h wo complete hue ya nhi individual chaiye then f.get() or f.join()

//        try{
//            System.out.println(f.get()); // wait krane ke liye
//        }catch (InterruptedException e){
//            throw new RuntimeException(e);
//        }catch (ExecutionException e){
//            throw new RuntimeException(e);
//        }

        f.join();//Returns the result value when complete, or throws an (unchecked) exception if completed exceptionally
        //f.join() -> unchecked //f.get() checked hai bs wait dono krte h main last me hi print hoga jab worker thread complete hojainge
        //.supplyasync() & .allof() dono CompletableFuture return krte h

        try {
            String f3 = CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(5000);
                    System.out.println(" Worker");
                } catch(Exception e) {

                }
                return "ok";
            }).get();//suppLyasync ke sath hi get Laga diya hai blocking call hai toh main badh me print hoga 5s ke
                } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Main");



        //.thenApply() --> jo result aaya h completableFuture ka uske sath kuch krna h

        CompletableFuture<String> f4 =CompletableFuture.supplyAsync(()->{
            try{
                Thread.sleep(5000);
                System.out.println("Worker");
            }catch (Exception e){

            }
            return "ok";
        }).thenApply(x->x+x); // do baar ok ok aiga

        System.out.println(f4.get());

        //.orTimeout() --> use .exceptionally() wrna timeout exception aigi

        CompletableFuture<String> f5 =CompletableFuture.supplyAsync(()->{
            try{
                Thread.sleep(5000);
                System.out.println("Worker");
            }catch (Exception e){

            }
            return "ok";
        }).orTimeout(1,TimeUnit.SECONDS).exceptionally(x->"Timeout occured");
        System.out.println(f5.get()); //1s ka timeout exception aiiga java.util.concurrent.TimeoutException so use .exceptionally Function accept krta h


        //in threadpool of 3 threads
        Executor executor = Executors.newFixedThreadPool(3);
        CompletableFuture.supplyAsync(()->{
            try{
                Thread.sleep(5000);
                System.out.println("Worker");
            }catch (Exception e){

            }
            return "ok";
        },executor).orTimeout(1,TimeUnit.SECONDS).exceptionally(s->"Timeout occured"); //means aap executor jo upar fixedthread pool banaya uske threads ka istemaal kroge


        //BY DEFAULT, COMPLETABLEFUTURE TASKS OFTEN RUN ON DAEMON THREADS DUE TO USE OF ForkJoinPool.commonPool.
        // You can control the thread type by providing a custom executor service. -- thread management pe control le skte h
        // The CompletableFuture task itself doesn't dictate whether its daemon or user thread
    }
}
