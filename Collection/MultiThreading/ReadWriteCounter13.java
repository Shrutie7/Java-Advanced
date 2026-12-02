package Collection.MultiThreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter13 {
    //because synchronized cannot distinguish between read and write operation because of which unnecessary blocking can happen
    // just Like Lock interface ReadWriteLock is also a interface and implementation class is ReentrantReadWriteLock

    // to distinguish between Read and write operation use ReentrantReadWriteLock()
    // ReadWriteLock allow multiple Threads to read resources concurrently as long as no thread is writing to it **
    // it ensures exclusive access for write operation **

    private int count = 0;
    private final ReadWriteLock Lock = new ReentrantReadWriteLock();

    //ReadWriteLock has 2 methods --> 1. readLock and 2. writeLock
    // 1. readLock --> returns the lock used for reading //2. writeLock--> returns the lock used for writing
    // so we need to keep a pair of readLock and writeLock one for reading one for writing the above line       private final ReadWriteLock Lock = new ReentrantReadWriteLock(); used just to get the readLock and writeLock

    private final Lock readLock = Lock.readLock();

    private final Lock writeLock = Lock.writeLock();

    //for writing
    private void increment() {
        writeLock.lock();
        try {
            count++;
            Thread.sleep(50);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            writeLock.unlock();
        }
    }

    //for reading

    private int getCount() {
        ReadWriteCounter13 readWriteCounter = new ReadWriteCounter13();
        readLock.lock(); // multiple threads can acquire this read lock in case of normal lock it's not possible there first thread has to release lock for another thread to take the lock
        // multiple threads can acquire read lock only & only when write lock is not acquired by another thread ****** bcoz readLock & writeLock are related they may have communication as both part of lock
        // it will check if writelock is acquired by another thread if yes then no other thread will acquire read lock if writelock nhi h then kitne bhi thread aake readlock acquire krsakta
        try {
            return count;
        } finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteCounter13 readWriteCounter = new ReadWriteCounter13();
        Runnable readtask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName() + " read: " + readWriteCounter.getCount());
                }
            }
        };
        Runnable writeTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    readWriteCounter.increment();
                    System.out.println(Thread.currentThread().getName() + " incremented");
                }
            }
        };


        //1. write Thread and 2 independent reader Thread doing same task count ko 10 bar dekhenge ek sath kare

        // multiple threads can acquire read lock in case of normal lock it's not possible there first thread has to release lock for another thread to take the lock
        // multiple threads can acquire read lock only & only when write lock is acquired by another thread ******bcoz readLock & writeLock are related they may have communication as both part of lock

        Thread writerThread = new Thread (writeTask, "Writer Thread");
        Thread readerThread1 = new Thread(readtask, "Reader Thread1");
        Thread readerThread2 = new Thread(readtask, "Reader Thread2");
        writerThread.start();
        readerThread1.start();
        readerThread2.start();

        //start krne ke badh 3 threads ko main thread is waiting for all 3 threads to finish also
        writerThread.join();
        readerThread1.join();
        readerThread2.join();

        System.out.println("Final count: "+readWriteCounter.getCount());

        //writer thread will increment 10 times --> 10 bar lock hoga 10 bar unlock hoga
        //jab writer thread chal raha hoga tab koi bhi readlock acquire nhi kraiga jab writer Lock unlock hogaya hoga tabhi readlock acquire hopaega tab 2 reader thread ne read krliya
        //fir jab writer thread 10 bar chal gya h then reader thread will print the count pehli bar wale and then 9 bar aur bcoz of CPU what it gives priority usne ek sath chala diya writer
        //readerThread pehli bar chale count: 1 but could not even print happen once writer thread ka sab print hogya h
        //to see correctly use Thread.sleep(50) after count++
        //cpu ke liye its a signal that Thread is in sleep state to give chance to other threads in that time but no guarantee but still increment hoga and readerThread chlega
        //but there is inconsistency same result will not come everytime
        //MAIN USECASE OF READWRITELOCK IS -->without using this unnecessary locking will happen of ReadLock also with normal lock also we may get same response but resources are not unlocking unnecessary locking toh nhi hori
    }
};