package Collection.Queue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class MainDelayQueue {
    public static void main(String[] args) throws InterruptedException {
        // DELAY QUEUE
        // THREAD SAFE UNBOUNDED BLOCKING QUEUE
        // Elements can only be taken from the queue when their delay has expired
        // Useful for scheduling tasks to be executed after a certain delay
        // INTERNALLY USES PRIORITY QUEUE

        //BlockingQueue<String> delayQueue = new DelayQueue<>(); //gives error pass a parameter that implement Delayed make a class DelayedTask that implements Delayed instead of String
        BlockingQueue<DelayedTask> delayQueue = new DelayQueue<>();

        delayQueue.put(new DelayedTask("Task1",5,TimeUnit.SECONDS));// add exception to main method signature
        delayQueue.put(new DelayedTask("Task2",3,TimeUnit.SECONDS));
        delayQueue.put(new DelayedTask("Task3",10,TimeUnit.SECONDS));


        while (!delayQueue.isEmpty()){
            DelayedTask task = delayQueue.take(); // Blocks until a task's delay has expired // top or front pe jo h wo nikalne ka try kera
            System.out.println("Executed: "+task.getTaskName()+" at "+System.currentTimeMillis());//to know konsa task execute hora pehle
        }

        //Task2 -> delay sabse kam the task1 then task3 will run
        //zyada priority means sabse kam delay
    }



}

class DelayedTask implements Delayed{
    private final String taskName;

    private final long startTime;

    public DelayedTask(String taskName,long delay,TimeUnit unit){
        this.taskName=taskName;
        this.startTime=System.currentTimeMillis()+unit.toMillis(delay);
    }

    @Override
    public long getDelay(TimeUnit unit) {
        //tells remaining delay -> kitna time aur bacha h
        long remaining = startTime - System.currentTimeMillis();
        return unit.convert(remaining,TimeUnit.MILLISECONDS);
    }

    @Override
    public int compareTo(Delayed o) {
        // Compares this object with the specified object for order
        if(this.startTime<((DelayedTask)o).startTime){
            return -1;
        }
        if(this.startTime>((DelayedTask)o).startTime){
            return 1;
        }
        return 0;
    }

    //getter

    public String getTaskName() {
        return taskName;
    }
}
//-> -ve -> o1 pehle o2 badh mein
//-> +ve -> o1 badh mein o2 pehle
//-> 0   -> o1==o2 equal h same preference


// QUEUE
//LINKED LIST
//PRIORITY QUEUE
//DEQUE - ARRAYDEQUE, LINKEDLIST, CONCURRENTLINKEDDEQUEUE(non blocking concurrent version thread safe lock free deque)

//FOR THREAD SAFETY
//BLOCKING QUEUE
//ARRAYBLOCKINGQUEUE
//LINKEDBLOCKINGQUEUE
//PRIORITYBLOCKINGQUEUE
// SYNCHRONOUSQUEUE
// DELAYQUEUE
// CONCURRENTLINKEDQUEUE (non blocking concurrent version thread safe lock free queue)

//BLOCKING QUEUE -> THREADS KO COORDINATE KRNA HO EK DUSRE SE LIKE PRODUCER CONSUMER BUT THERE IS CASE WHERE WE DONT WANT TO BLOCK THREAD BUT WANT TO ACCESS QUEUE
//this is where non blocking thread safe queues come into picture -> ConcurrentLinkedQueue