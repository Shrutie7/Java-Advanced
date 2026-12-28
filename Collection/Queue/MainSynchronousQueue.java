package Collection.Queue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;

public class MainSynchronousQueue {
    public static void main(String[] args) {
        //SYNCHRONOUS QUEUE
        //CREATES A SYNCHRONOUS QUEUE -> ORDERED -> EACH INSERT OPERATION MUST WAIT FOR A CORRESPONDING REMOVE OPERATION BY ANOTHER THREAD AND VICE VERSA
        // insert ke badh next insert nhi hoga jab tak pehle wala remove nhi hojata
        // it cannot store elements, capacity of atmost 1 element


        BlockingQueue<String> queue = new SynchronousQueue<>();

        Thread producer = new Thread(()->{
            try{
                System.out.println("Producer is waiting to transfer");
                queue.put("Hello from producer");
                System.out.println("producer has transformed the message");
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                System.err.println("Producer was interrupted");
            }
        });

        Thread consumer = new Thread(()->{
            try{
                System.out.println("Consumer is waiting to recieve ");
                String message = queue.take();
                System.out.println("Consumer recieved: "+message);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                System.err.println("Consumer was interrupted");
            }
        });

        producer.start();
        consumer.start();
        //jab producer ne transfer krdiya message tabhi consumer ne recieve kiya h


    }
}
