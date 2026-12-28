package Collection.Queue;

import java.util.concurrent.*;

public class TaskSubmissionSystemConcurrentLinkedQueue {
    //private static BlockingQueue<String> taskQueue = new LinkedBlockingQueue<>(); //BLOCKING


    private static ConcurrentLinkedQueue<String> taskQueue = new ConcurrentLinkedQueue<>();

    public static void main(String[] args) {
        //BLOCKING QUEUE - THREADS KO COORDINATE KRNA HO EK DUSRE SE LIKE PRODUCER CONSUMER BUT THERE IS CASE WHERE WE DONT WANT TO BLOCK THREAD BUT WANT TO ACCESS QUEUE
        // this is where non-blocking thread safe queues come into picture -› ConcurrentLinkedQueue

        // ConcurrentLinkedQueue-> An implementation of the Queue interface that supports LOCK-FREE, THREAD SAFE OPERATIONS

        // Blocking queue -> put & put -> not work together
        //                -> put & take - not work together booz blocking
        // ConcurrentLinkedQueue this 2 simultaneously can occur hence HIGH THROUGHPUT


        // taskSubmissionSystem -> multiple producers continually add task and multiple consumer process krre task ko
        // concurrency w/o slowing each other producer and consumer


        // producer and consumer create with infinite loop such that task + current mili secis added in taskQueue
        // put -> puts a lock such that aur koi access nhi krpaega queue
        // while we are adding a new task we should not block consumer (specific requirement) - to achieve this ***LOCK FREE THREAD SAFE OPERATION use ConcurrentLinkedQueue***
        // ConcurrentLinkedQueue ->no put -> add and poll - reference also ConcurrentLinkedQueue, bcoz no blocking exception will be not InterruptedException
        // ConcurrentLinkedQueue --> no blocking so performance improve --> has LOCK FREE THREAD SAFE OPERATION -->uses Compare and swap method internally Linkedlist hogi tail and head there
        // ConcurrentHashMap also LOCK FREE THREAD SAFE OPERATION uses Compare and swap method --> while adding we are adding at tail so we see where is the pointer before adding and when actually adding then also check where pointer us ( as multithreaded env) tail wahi h na then add (otw maybe some other thread came and added there) so RETRY *****
        Thread producer = new Thread(()->{
            while(true){
                try{
                    taskQueue.add("Task: "+System.currentTimeMillis()); //ADDS TASK(WILL USE LOCK INTERNALLY --> in case of LinkedBlockingQueue only)
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        Thread consumer = new Thread(()->{
            while (true){
                try {
                    String task = taskQueue.poll();
                    System.out.println("Processing: "+task);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        producer.start();
        consumer.start();




    }
}
