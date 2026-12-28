package Collection.Queue;


import java.util.Comparator;
import java.util.concurrent.*;

class Producer implements Runnable{

    private BlockingQueue<Integer> blockingQueue;

    private int value = 0 ;

    //constructor shared queue in which consumer and producer play
    public Producer(BlockingQueue<Integer> blockingQueue){this.blockingQueue = blockingQueue;}

    //infinite loop chlra
    @Override
    public void run() {
        while (true){
            try{
                System.out.println("Producer produced: "+value);
                blockingQueue.put(value++);
//                blockingQueue.offer(value++); //RUNS IMMEDIATELY //no use bcoz ye block nhi krega // can pass time also as 2nd param
                Thread.sleep(1000); //sleep thread for 1000 ms to see

            }catch (Exception e){
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }
        }
    }
}

class Consumer implements Runnable{

    private BlockingQueue<Integer> blockingQueue;

    //constructor shared queue in which consumer and producer play
    public Consumer(BlockingQueue<Integer> blockingQueue) {this.blockingQueue = blockingQueue;}

    //infinite loop chlra queue me se nikalenge using take method agr nhi h kuch then wait * bcoz this thread can also run first so WAIT UNLESS PRODUCER PRODUCE VALUE THEN IT WILL PRINT AND WAIT 1000 MS
    @Override
    public void run() {
        while (true){
            try{
                Integer value = blockingQueue.take();
                System.out.println("Consumer consumed: "+ value);
                Thread.sleep(1000); // sleep thread for 1000 ms to see
            }catch (Exception e){
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }
        }
    }
}
public class MainBlockingQueue {
    public static void main(String[] args) {
        // QUEUE
        // LINKEDLIST AS QUEUE
        // PRIORITY QUEUE
        // DEQUE - 1. LINKED LIST 2. ARRAY DEQUE
         /*all above queue are not thread safe */

        //BLOCKING QUEUE
        // WAIT FOR QUEUE TO BECOME NON-EMPTY // WAIT FOR SPACE
        // simplify concurrency problems like producer-consumer
        // standard queue --> immediately
                // empty --> remove (no waiting)
                // full--> add (no waiting)
        // BLOCKING QUEUE
                // put - Blocks if the queue is full until space becomes available (rakh rhe ho)
               // take --> Blocks if the queue is empty until an element becomes available (le rahe ho)
               // offer -- Waits for space to become available, up to specified timeout (rakh rhe ho)

        // BlockingQueue - interface hence write its implementation class --> ArrayBlockingQueue
        BlockingQueue<Integer> blockingQueue = new ArrayBlockingQueue<>(5);
        //A bounded, blocking queue backed by a CIRCULAR array --> fixed capacity ki blocking queue
        // LOW MEMORY OVERHEAD
        // SINGLE LOCK --> PRODUCER AND CONSUMER BLOCK EACH OTHER --> deque and enqueue operation share lock
        // uses a single lock for both enqueue and deque operations
        // if threads increases then wait keeps increase frguent blocking happen
        // more threads --> problem


        //shared queue passed in both producer and consumer
        Thread producer = new Thread(new Producer(blockingQueue));
        Thread consumer = new Thread(new Consumer(blockingQueue));
        producer.start();
        consumer.start();
        //agar chize bhar jati h then producer wait for consumer to consume
        //agar chize khali h then consumer waits till producer produces value






        //LINKED BLOCKING QUEUE
        // OPTIONALLY BOUNDED QUEUE -> DENA H DO CAPACITY, OTW CREATES A LINKEDBLOCKINGQUEUE WITH Integer.Max_Value as capacity
        // NOT GIVING CAPACITY -> UNBOUNDED -> RISK -> OUT OF MEMORY ERROR -> SO KEEP BOUNDED

        BlockingQueue<Integer> blockingQueue1 = new LinkedBlockingQueue<>(); // Integer.Max_Value as capacity
        //LINKED BLOCKING QUEUE
        // optionally bounded backed by linkedList
        // Uses two separate locks for enqueue and deque operation (overall throughput increase -> waiting kam hojati h )
        // Higher Concurrency between producer and consumers (waiting less )

        /*
        //ARRAY BLOCKING QUEUE -> KAM THREADS H
        //LINKED BLOCKING QUEUE-> ZYADA THREADS H
        */



        //PRIORITYBLOCKING QUEUE
        // UNBOUNDED // NOT SORTED
        // Creates a PriorityBlockingQueue with default initial capacity = 11 that orders its elements according to their natural ordering
        BlockingQueue<String> blockingQueue2 = new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        //BINARY HEAP AS ARRAY AND CAN GROW DYNAMICALLY
        // HEAD IS BASED ON THEIR NATURAL ORDERING OR A PROVIDED COMPARATOR Like priority queue
        // here if in producer consumer there is some priority that also can be taken into account

        // unbounded so put method doesn't block as space always available ***********
        blockingQueue2.add("Apple");
        blockingQueue2.add("banana");
        blockingQueue2.add("cherry");
        System.out.println(blockingQueue2); // [cherry,apple,banana] -> means only head is based on reverse order as the comparator is given in the constructor

    }
}
