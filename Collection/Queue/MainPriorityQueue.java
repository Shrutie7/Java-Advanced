package Collection.Queue;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MainPriorityQueue {
    public static void main(String[] args) {
        // part of QUEUE INTERFACE
        // orders elements based on their natural ordering (for primitives-> integers/strings-> lowest first)
        // for custom class implement using comparable for natural ordering // w/o natural ordering using comparator
        // CUSTOM COMPARATOR FOR CUSTOMISED ORDERING -> *****MEANS AT HEAD IS AT HIGHEST PRIORITY*****
        // DOES NOT ALLOW NULL ELEMENTS
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(15);
        pq.add(10);
        pq.add(30);
        pq.add(5);

//        System.out.println(pq.peek()); // 5 --> highest priority -> natural ordering for integers
//        System.out.println(pq.remove());
//        System.out.println(pq.peek());//10

//        System.out.println(pq); // NOT SORTED --> we are not sorting here to know the priority here we only care abt what is at head***** andr kya horaha matlab nhih so remove/poll krke hi malum padega priority ka

        while(!pq.isEmpty()){
            System.out.println(pq.poll());//jab tk pq khali nhi hojaiga tab tak elements remove krte jaiye
        }


        //NATURAL ORDERING SE HEAD ME MOST PRIORITY ELEMENT COMES SO WE CAN REMOVE IT/POLL
        // internal working of priority queue
        // PriorityQueue Is implemented as a min-heap by default (for natural ordering)
        // min-heap -> binary tree -> every node value is equal to or less than their child nodes --> AT TOP NODE IS THE SMALLEST ELEMENT --> ROOT
        // MIN-HEAP -> TIME COMPLEXITY -> O(log n) =-> any insertion, remove top node -> O(log n), peek at top->O(1)
        // O(Log n) --> aadhe iteration krke check krna left or either right, full iteration is O(n)

        // custom order other than natural order we can give Comparator. reverseOrder()


        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.reverseOrder());//DESCENDING ORDER
        PriorityQueue<Integer> priorityQueue1 = new PriorityQueue<>((x,y)->y-x);//DESCENDING ORDER // can also write custom comparator on CUSTOM.POJO CLASS
        priorityQueue.add(15);
        priorityQueue.add(10);
        priorityQueue.add(30);
        priorityQueue.add(5);

        System.out.println(priorityQueue);//NOT SORTED --> --> we are not sorting here to know the priority here we only care abt what is at head***** andr kya horaha matlab nhi h so remove/poll krke hi malum padega priority ka
        while (!priorityQueue.isEmpty()){
            System.out.println(priorityQueue.poll());//jab tk pq khali nhi hojata tab tak elements remove krte jaiye
        }
    }
}

