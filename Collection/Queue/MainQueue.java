package Collection.Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class MainQueue {
    public static void main(String[] args) {
        //QUEUE → FIFO
        // A DATA STRUCTURE THAT WORKS ON FIFO (FIRST IN FIRST OUT) PRINCIPLE
        // STACK -> LIFO

        // QUEUE -> INTERFACE -> ELEMENTS ARE ADDED AT THE END AND REMOVED FROM THE FRONT
        // enqueue(Add)/(OFFER)-at end, ADD -> THROWS EXCEPTION, OFFER -DOES NOT THROWS EXCEPTION
        // dequeue (remove) / (POLL)- head, REMOVE ->THROWS EXCEPTION, POLL -> DOES NOT THROWS EXCEPTION
        // peek- (see head) (Peek) / (ELEMENT), ELEMENT -> THROWS EXCEPTION, PEEK -> DOES NOT THROWS EXCEPTION


        // IMPLEMENTATION CLASS OF QUEUE -> LINKED LIST, PRIORITY QUEUE ,


        // LINKEDLIST CAN ACT AS STACK CAN ACT AS QUEUE ALSO
        LinkedList<Integer> list = new LinkedList<>();
        //AS STACK
        list.addFirst(1);//PUSH IN STACK
        list.addFirst(2);
        list.addFirst(3);
        list.removeFirst();//POP FROM STACK


        LinkedList<Integer> list1 = new LinkedList<>();
        //AS QUEUE
        list1.addLast(1); //add or addLast same only //ENQUEUE
        list1.addLast(2);
        list1.addLast(3);
        System.out.println(list1);

        Integer i = list1.removeFirst(); //DEQUEUE
        System.out.println(list1);
        list1.getFirst();//PEEK

        //COMPLEXITY IN LINKED LIST --> addFirst, addLast etc
        //SO QUEUE INTERFACE INTRODUCED

        Queue<Integer> queue = new LinkedList<>();
        //QUEUE INTERFACE DONT HAS THESE METHODS -> addFirst, addLast, removeFirst etc. LinkedList has them QUEUE HAS ADD, PEEK , REMOVE
        //LINKEDLIST IS IMPLEMENTATION CLASS OF QUEUE

        queue.add(1); //PUSH IN STACK
        queue.add(2);
        queue.add(3);
        queue.remove();

        System.out.println(queue);
        queue.peek();

        Queue<Integer> queue1 = new LinkedList<>();
        queue1.add(1);
        System.out.println(queue1.size());
        queue1.remove();
//        System.out.println(list1.remove()); throws exception if empty NoSuchElementException
        System.out.println(queue1.poll()); //better NO EXCEPTION //NULL return if empty


        System.out.println(queue1.peek()); //null better NO EXCEPTION
//        System.out.println(queue1.element()); //throws exception if empty NoSuchElementException

        Queue<Integer> queue2 = new ArrayBlockingQueue<>(2); // fixed size of 2
        queue2.add(1); // Also return true / false -> add hua h then true otw false
        queue2.offer(2);
//        queue2.add(3); // throws exception IllegalStateException -> QUEUE FULL
        queue2.offer(3); // return true / false -> add hua h then true otw false doesnt throw exception


    }
}
