package Collection.MultiThreading;

import java.util.concurrent.*;

//use COUNTDOWNLATCH // with executorservice or with manual thread
// --> ek ya ek se zyada thread ke completion ka wait krana h
//in its constructor pass a no kitne operation karane h // countdown chlega jab tak wo sare operation hogye then tala khul jaiga main thread chl jaiga main thread ko block krta h)

//. await() - wait here main method unlimited, can give await(timeout, timeunit) utne sec hi wait krega fir
// .countDown() - in finally block


//kab use krna h countDownLatch?????
//multiple threads ko complete hone ka wait krana h use countDownLatch
//dont use in case **reusablity** bcoz countDownLatch is not reusable once count reaches 0 it cannot be reset

//cannot reuse CountDownLatch use **********Cyclic Barrier******
public class CountDownLatch26 {
    public static void main(String[] args) throws ExecutionException,InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        Future<String> future1 = executorService.submit(new DependentService());
        Future<String> future2 = executorService.submit(new DependentService());
        Future<String> future3 = executorService.submit(new DependentService());
        // say these r 3 dependent services
        future1.get();
        future2.get();
        future3.get();

        System.out.println("All dependent services finished starting main service ");
        executorService.shutdown();

        //CountDownLatch with executor Service
        //baar baar .get() kree h can use .invokeAll() also pass list but easy way to use CountDownLatch
        //main thread has to wait for these 3 dependent services --> use COUNTDOWNLATCH --> ek ya ek se zyada thread ke completion ka wait krana h
        int numberOfServices = 3 ;
        ExecutorService executorService1 = Executors.newFixedThreadPool(numberOfServices);
        CountDownLatch latch = new CountDownLatch(numberOfServices);

        executorService1.submit(new DependentService1(latch));
        executorService1.submit(new DependentService1(latch));
        executorService1.submit(new DependentService1(latch));

        latch.await(5,TimeUnit.SECONDS); // main will wait here 3 threads will run parallely sleep for 2s then main will print

        System.out.println("Main");
        executorService1.shutdown();


        //CountDownLatch with manual thread
        int numberOfServices1 = 3 ;
        CountDownLatch latch1 = new CountDownLatch(numberOfServices1);

        for (int i = 0; i <=numberOfServices1; i++) {
            new Thread(new DependentService2(latch1)).start();
        }

        latch1.await(5,TimeUnit.SECONDS);

        System.out.println("Main"); // main pehle chl jaiga 5s me and 6s lag rhe h task ko in DependentService2 fir task print hoga

        //to shutdown workerThreads use .shutDownNow() main khtm hoga khtm workerThreads bhi nhi ruk rhe 6s tak fir
        //executorService1.shutdownNow();
    }
}

class DependentService implements Callable<String>{
    @Override
    public String call() throws Exception{
        System.out.println(Thread.currentThread().getName() + " service started ");
        Thread.sleep(2000);
        return "ok";
    }
}

class DependentService1 implements Callable<String>{

    private final CountDownLatch countDownLatch;

    public DependentService1(CountDownLatch countDownLatch){this.countDownLatch=countDownLatch;}

    @Override
    public String call() throws Exception{
        try{
            System.out.println(Thread.currentThread().getName() + " service started ");
            Thread.sleep(2000);
        }finally {
            countDownLatch.countDown();
        }
        return "ok";
    }
}

class DependentService2 implements Runnable{

    private final CountDownLatch countDownLatch;
    public DependentService2(CountDownLatch countDownLatch){this.countDownLatch = countDownLatch;}

    @Override
    public void run(){
        try{
            System.out.println(Thread.currentThread().getName() + " service started ");
            Thread.sleep(6000);
        }
        catch(InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            countDownLatch.countDown();
        }
    }
}