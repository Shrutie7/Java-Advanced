package Collection.Queue;

import java.util.concurrent.ConcurrentLinkedDeque;

public class MainConcurrentLinkedDeque {

    private static ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();

    public static void main(String[] args) {
       //concurrent version of deque --> //LOCK FREE NON BLOCKING THREAD SAFE DOUBLE ENDED QUEUE
        //USES CAS STRATEGY

        deque.add("Element1");
        deque.addFirst("Element7");
        deque.addLast("Element5");

        System.out.println(deque);

        String first = deque.removeFirst();
        String last = deque.removeLast();

        // we can create 2 threads producer consumer deque use krre work in multithreaded env
    }
}
