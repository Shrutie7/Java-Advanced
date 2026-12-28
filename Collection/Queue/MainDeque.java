package Collection.Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class MainDeque {
    public static void main(String[] args) {
        //DEQUE -> double-ended queue
        // allows insertion and removal of elements from both ends
        // normal queue -> insert peeche se niklega aage se
        // DEQUE -> 1. LINKEDLIST ACTING AS DEQUE 2. ARRAYDEQUE (FASTER)

        // VERSATILE THAN REGULAR QUEUES AND STACKS BECAUSE THEY SUPPORT ALL THE OPERATIONS OF BOTH


        /*
        INSERTION METHODS
        addFirst(E e): Inserts the specified element at the front
        addLast(E e): Inserts the specified element at the end
        offerFirst(E e): Inserts the specified element at the front if possible
        offerLast(E e): Inserts the specified element at the end if possible
        */


        /*
        REMOVAL METHODS
        removeFirst() : Retrieves and removes the first element
        removeLast(): Retrieves and removes the last element
        pollFirst(): Retrieves and removes the first element, or returns null if empty
        pollLast(): Retrieves and removes the last element, or returns null if empty
        */

        /*
        EXAMINATION METHODS
        getFirst(): Retrieves but does not remove, the first element
        getLast(): Retrieves but does not remove, the last element
        peekFirst(): Retrieves but does not remove, the first element, or returns null if empty
        peekLast(): Retrieves but does not remove, the last element, or returns null if empty
        */

        /*
        STACK METHODS
         push(E e): Adds an element at the front(equivalent to addFirst(E e))
         pop(E e): Removes and returns the first element(equivalent to removeFirst(E e))
         */

        Deque<Integer> deque1 = new ArrayDeque<>(); // ARRAYDEQUE IS RESIZABLE ARRAY IMPLEMENTATION OF THE DEQUE interface
        //ArrayDeque -> likely faster than STACK when used as stack and faster than LinkedList when used as a QUEUE


        //ARRAYDEQUE -> INTERNAL ARRAY size full then size doubles -> FASTER ITERATION CONITGUOUS MEMORY ALLOCATION, LOW MEMORY (NO STORING OF POINTERS), NO NULL ALLOWED
        //internal array is CIRCULAR -> HEAD AND TAIL 2 POINTER, plays with indexes, HEAD AND TAIL UNHE KHISAKTE H, means hame khiskana nhi padta elements ko when we do removeFirst
        // INTERNAL ARRAY size full means HEAD AND TAIL at same point then SIZE DOUBLES --> thats y faster
        // NO NEED TO SHIFT ELEMENTS, JUST SHIFT HEAD AND TAIL

        deque1.addFirst(10); // head--
        deque1.addLast(20); // tail ++ tail at end "wrap around" aage aajaiga
        deque1.offerFirst(5);
        deque1.offerLast(25);
        //[5,10,20,25]
        System.out.println(deque1);
        System.out.println("First element:"+deque1.getFirst());//5
        System.out.println("Last element:"+deque1.getLast());//25
        deque1.removeFirst(); //REMOVES 5 // will throw exception
        deque1.pollLast(); // REMOVES 25 //will not throw exception
        System.out.println(deque1);
        //Current Deque: [10,20]
        for (int num : deque1){
            System.out.println(num);
        }


        Deque<Integer> deque2 = new LinkedList<>();
        //USE ARRAYDEQUE IF YOU WANT TO IMPLEMENT DEQUE UNLESS U HAVE SPECIFIC REQUIREMENT OF LINKED LIST
        //Linked list insertion in between / deletion somewhere in middle is quicker

        deque2.remove(); // object wala remove // linked list pointers k sath unlike arrayDeque
    }
}
