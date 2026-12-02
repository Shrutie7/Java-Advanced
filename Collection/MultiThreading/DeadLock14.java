package Collection.MultiThreading;

//when a method is declared with synchronized keyword means the method will acquire the intrinsic lock of the object the method belongs to
class Pen{

    //means below method acquired lock of pen and trying to acquire lock of paper thread2
    public synchronized void writeWithPenAndPaper (Paper paper) {
        System.out.println(Thread.currentThread().getName() + " is using pen" + this + " and trying to use paper ");
        paper.finishWriting();//paper class ka finishWriting method also synchronized // yeh tab chlega jab iske pas paper ka Lock hoga
        // isko paper ka lock chaiye means lock pen ka h iss method k pas and try krra paper ka lock ko acquire krne ki krra
    }
    public synchronized void finishwriting(){
        System.out.println(Thread.currentThread().getName() +": finished using pen "+this);
    }
}

class Paper {
    //means below method acquired lock of paper and trying to acquire lock of pen thread1
    public synchronized void writeWithPaperAndPen(Pen pen) {
        System.out.println(Thread.currentThread().getName() + " is using paper" + this + " and trying to use pen ");
        pen.finishwriting();//pen class ka finishWriting method also synchronized // yeh tab chlega jab iske pas pen ka lock hoga
        // isko pen ka lock chaiye means lock paper ka h iss method k pas and try krra pen ka lock ko acquire krne ki krra
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " : finished using paper " + this);
    }
}

//both dependent on each other

class Task1 implements Runnable{

    private Pen pen;

    private Paper paper;

    public Task1(Pen pen, Paper paper){
        this.pen=pen;
        this.paper=paper;
    }
    @Override
    public void run(){
        pen.writeWithPenAndPaper(paper);//thread1 locks pen and tries to lock paper
    }
}


class Task2 implements Runnable{

    private Pen pen;

    private Paper paper;

    public Task2(Pen pen, Paper paper){
        this.pen=pen;
        this.paper=paper;
    }

    //use synchronized keyword
    // pehle pen pe lock Lagaye then paper pe ,
    //to make sure Thread2 paper pe lock tabhi Lagaye when it has pen ka lock
    // but pen ka lock is with thread1 & paper ka lock bhi ajaega kyuki bcoz ab tk thread2 chala nhi h thread2 chlne k Liye uske pas pen ka lock hona chaiye tabhi paper ka lock acquire kr paiga

    @Override
    public void run() {
        synchronized (pen) {//it will make sure thread2 paper pe lock tabhi lagaye jab uske pas pen ka lock h
            paper.writeWithPaperAndPen(pen);//thread2 locks paper and tries to lock pen
        }
    }
}


public class DeadLock14 {

        //DEADLOCK - situation in multithreading where 2 or more threads are blocked forever waiting for each other to release a resource.
        // This typically occurs when 2 or more threads have circular dependencies on a set of locks
        //A(pen) ---dono ek dusre ko forever wait krre kaam kuch nhi hoga --B(paper)

        // Deadlocks typically occurs when 4 coffman conditions are met simultaneously

        //1. MUTUAL EXCLUSION: Only 1 thread can access a resource at a time. (critical section me lock hona chaiye tabhi wait hoga ek dusre ka)
        //2. HOLD AND WAIT: A thread holding atleast 1 resource is waiting to acquire additional resources held by another thread
        //3. NO PREEMPTION : Resources cannot be forcibly taken from threads holding them (cheen nhi skte) they must be released voluntarily by the thread holding it
        //4. CIRCULAR WAIT: A set of threads is waiting for each other in a circular chain

    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "Thread1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread2");

        thread1.start();
        thread2.start();

        //infinitely chalega trying to use pen trying to use paper message aara deadlock h forcibly close krna padega program

        // common approach to resolve deadlock such that all threads acquire lock in consistent order ~~ means multiple threads who want to acquire lock and multiple resource should acquire resource in same sequence
        //issue is run method of both task Thread class
        //ordering change consistent ordering --> to resolve deadlock
    }
}

//Without any fix (original idea)
//Thread-1
//Locks Pen
//then tries to lock Paper
//Thread-2
//Locks Paper
//then tries to lock Pen
//Thread-1: has Pen, waiting for Paper
//Thread-2: has Paper, waiting for Pen

//Both are waiting for each other forever (circular wait)
//That is deadlock

//Deadlock happens only when threads acquire locks in DIFFERENT ORDER, # Make ALL threads acquire locks in the SAME ORDER

//Pen → Paper Thread1 already follows this but originally Thread2 dont
//What synchronized(pen) in Task2 ACTUALLY does //Thread-2 CANNOT touch paper unless it FIRST gets Lock of pen

// Thread1 takes pen lock first, then paper Lock, finishes work, and automatically releases both locks when the synchronized method ends.
//Thread2 DOES run, but it is forced to wait at synchronized(pen) until Thread1 releases the pen Lock.
//Because of this, Thread2 can never grab paper first.
// Both threads now take locks in the SAME order:
//Pen → Paper

// Thread2 waits
//Thread1 finishes and releases locks automatically
//Thread2 continues
//No deadlock

//One-Line summary (remember this:
//We didn't stop Thread; we Just forced both threads to take locks in the same order, so circular wait (deadlock) is impossible.
