package Collection.MultiThreading;

//how notify works??
//lock is on sharedResource object jaise hi notify() run kiya h dusre thread jo ki wait krra h lock lagane ka try kera h jo ki
// access krne ka try krra same obj usko notify krre ki aap ab access krsakte h
//if more than 1 thread is waiting use notify all say 1 producer multiple consumer use notifyAll

class SharedResource {
    private int data;

    private boolean hasData;

    public synchronized void produce(int value) {

        //buffer me data h already producer produce nhi krega data wait krna
        // notify() & wait() used with synchronized

        while (hasData) {//if data h already buffer mein wait --> gives exception enclose in try catch --> no need to produce
            try {
                wait(); // producer wait kera ki consumer data ko consume krle pehle fir mai aage produce krunga
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();//to restore its state
            }
            data = value;
            hasData = true;
            System.out.println("Produced: " + value);
            notify();//notify consumer thread ko ki consume krlijiye
        }
    }

    public synchronized int consume() {
//consume tab krega jab data hoga buffer me agar data nhi h then wait
        while (!hasData) {
            try {
                wait();//consumer wait krra ki producer pehle data ko produce krle fir mai aage consume krunga
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();//to restore its state
            }
        }

        hasData = false;
        System.out.println("Consumed: " + data);
        notify();//notify producer ko hasData is false ki wait krna khtm krdijiye produce new data return data;
        return data;// buffer khali
    }
}
//Producer produce kre data when hasData is true and consumer consume kre data when hasData is true (say buffer me data h)

class Producer implements Runnable {
    private SharedResource sharedResource;

    public Producer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.produce(i);
        }
    }
}
class Consumer implements Runnable {
    private SharedResource sharedResource;

    public Consumer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.consume();
        }
    }
}

public class ThreadCommunication15 {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        Thread producerThread = new Thread(new Producer(sharedResource)) ;
        Thread consumerThread = new Thread(new Consumer(sharedResource)) ;
        producerThread.start();
        consumerThread.start();

        //producer produce kera and consumer ko notify krra consumer consume kera and producer ko notify kra
    }
}


//without proper communication mechanisms, threads might end up in inefficient busy-waiting states leading to wastage of CPU resources and potential deadlocks
//methods for inter thread communication can only be called within a synchronized context -- synchronized method/block ke andr hi in methods ko call krsakte h
// wait --> current thread ko bolta h lock ko release krke wait kariye until dusra thread notify / notifyAll nhi chala dete
//notify --> wakes up a single thread that's waiting
//notifyAll --> wakes up all thread that are waiting

//problem w/o Thread communication :
// 1. Thread ko continually check kena hoga conditions jisme cpu waste hota h
// ex producer(produces data) // ex consumer (consumes data) // w/o proper inter thread communication consumer has to continually check ki kab data aara producer se -
// cpu wastage
// better if producer itself can tell new data come -- cpu ko bachata h thread communication