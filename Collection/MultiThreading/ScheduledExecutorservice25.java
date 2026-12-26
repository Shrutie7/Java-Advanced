package Collection.MultiThreading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorservice25 {
    public static void main(String[] args) {

        //after a certain delay or periodically a task has to be done use scheduledExecutorService
        // ScheduledExecutorService extends ExecutorService which extends Executor
        //1. .schedule() //2 methods -->--> with runnable, delay, timeunit --> with callable, delay, timeunit

        ScheduledExecutorService schedulor = Executors.newScheduledThreadPool(1);

        ScheduledFuture<?> schedule = schedulor.schedule(() -> System.out.println("Task executed after 5 second delay!"),
                5,
                TimeUnit.SECONDS);


        //to do a task at regular intervals
        //2. .scheduleAtFixedRate() ->ruunable, initialDelay, period, Timeunit
        ScheduledFuture<?> scheduledFuture1 = schedulor.scheduleAtFixedRate(() ->
                        System.out.println("Task executed after 5 second delay!"), 
                5, 
                5,
                //initially 5s ka delay then har 5s ka gap k badh print hoga
                TimeUnit.SECONDS);


        //3. scheduLeMithFixedDelay()
        ScheduledFuture<?> scheduledFuture = schedulor.scheduleWithFixedDelay(()->
                System.out.println("Task executed after 5 second delay!"),
                5,
                5,
                TimeUnit.SECONDS);


        //schedulor.shutdown(); // shutdown scheduler jab sare kaam khtm hojaiye

        // in case of schedule() task goes into the queue immediately so scheduler waits for task to complete
        // but in case of scheduleAtFixedRate it does periodic task so if we run shutdown it may not get time to come, in scheduleAtFixedRate
        // so for shutdown make another task 20 s k badh schedulor shutdown
        // so every 5s k badh scheduleAtFixedRate runs then after 20s shutdown


        schedulor.schedule(()->{
            System.out.println("Initiating shutdown");
            schedulor.shutdown();
        },20,TimeUnit.SECONDS);


    }
}

//SchedutedExecutorService
//all methods return ScheduledFuture // has .get() .cancel() etc
//1. .schedule() //2 methods -->--> with runnable, delay, timeunit --> with callable, delay, timeunit
//2. scheduleAtFixedRate() // to do a task at regular intervals irrespective the task may take more time after the initial delay we need to do another task if even first task is running --> runnable, initialDelay, period, TimeUnit
//3. .scheduleWithFixedDelay()// ek task khtm hone ke badh kitna delay(intezar) kre to start next task no overlapping