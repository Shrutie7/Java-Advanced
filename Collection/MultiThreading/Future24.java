package Collection.MultiThreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Future24 {
    public static void main(String[] args) {

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<Integer> future = executorService.submit(() -> {
            try {
                Thread.sleep(2000); // 2s wait

            } catch (InterruptedException e) {
            }
            System.out.println("hello");
            return 42;
        });

        Integer i = null;
         try{

             //Integer i1 = future.get(1,TimeUnit.SECONDS); // wait krega 1s agar result ajata h then good otw throws timeout exception// but thread is sleeping for 2s so throw Timeout exception
             //System.out.println(i1);

             System.out.println(future.isDone()); // task complete hogya h to true dega otw false
             i = future.get();// wait krega
             System.out.println(i);
         }catch (ExecutionException | InterruptedException
                 //| TimeoutException
                 e
         ){
             System.out.println("Exception occured "+e);
         }

         try {
             Thread.sleep(1000);
         } catch (InterruptedException e) {
             System.out.println(e);
         }
         future.cancel(false); // task chl ra nhi chl ra cancel krna hi h - true // task chl ra h toh interrupt mat kre -false
        System.out.println(future.isCancelled());
        System.out.println(future.isDone()); // done means completed successfully or just terminated so true aiga
        executorService.shutdown();
    }
}

//.get()
//.isDone() -> wait nhi krega check krega isDone or not
//.isCancelled()
//.get(time) -> itne time tk wait krke return krdo
//.cancel() -> task ko cancel krna h - // task chl ra nhi chl ra cancel krna h - true
// task chl ra h to interrupt mat kre -false - compete hoga task and cancel hoga so isCancelled true and isDone true