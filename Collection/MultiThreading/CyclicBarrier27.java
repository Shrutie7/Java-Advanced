package Collection.MultiThreading;

import java.util.concurrent.*;

// CYCLIC BARRIER - UNLIKE COUNTDOWNLATCH CYCLIC BARRIER MAIN THREAD KO BLOCK NHI KRTA H, UNLIKE COUNTDOWNLATCH CYCLIC BARRIER KO RESET KRSAKTE H
// kab use krna ?????
// USE THIS WHEN U MAKE SURE THAT CERTAIN NO OF THREADS REACH A SPECEFIC PT BEFORE ANY OF THEM PROCEED
// reset krsakte ho unLike COUNTDOWNLATCH

// CYCLIC BARRIER  --> multiple worker THREADS WAIT UNTIL A SPECEFIC OINT UNTIL ALL THREADS HAVE REACHED THAT PT. WHEN LAST THREAD COMES ON THAT PT/ON THAT BARRIER THEN THREADS R RELEASED
public class CyclicBarrier27 {
    public static void main(String[] args) throws BrokenBarrierException, InterruptedException {

        int numberOfServices = 3;
        ExecutorService executorService1 = Executors.newFixedThreadPool(numberOfServices);
        CyclicBarrier barrier = new CyclicBarrier(numberOfServices);
        executorService1.submit(new DependentService7(barrier));
        executorService1.submit(new DependentService7(barrier));
        executorService1.submit(new DependentService7(barrier));

        System.out.println("Main");

        barrier.reset();
        barrier.getParties(); // Returns the number of parties required to trip this barrier.numberOfServices hi parties h // Trip means meeting at the barrier point
        barrier.getNumberWaiting(); // returns any specefic pt pe kitne no of parties r waiting
        executorService1.shutdown();
    }
}

class DependentService7 implements Callable<String>{

    private final CyclicBarrier cyclicBarrier;

    public DependentService7(CyclicBarrier cyclicBarrier){this.cyclicBarrier = cyclicBarrier;}
    @Override
    public String call() throws Exception{
        System.out.println(Thread.currentThread().getName()+" service started ");
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName()+" is waiting at barrier ");

        cyclicBarrier.await();//Waits until all parties have invoked await on this barrier // yaha pe intezaar krta h har worker thread barrier , ek hi h multiple implementation class hosakti h same barrier bhej rhe to all implementation classes

        return "ok";
    }
}

//ex:
//say u go for movie w a friend grp until last person comes u wait for him and then only start the movie so u wait at entrance until last person arrives jab sab enter honge then u start movie

//similarly a cyclic barrier works it waits at barrier.await (har worker thread yaha intezaar krte h) for the last thread and then releases all thread