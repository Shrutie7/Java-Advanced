package Collection.MultiThreading;

public class ExecutorFramework20 {
    public static void main(String[] args) {

        long startTime = System.currentTimeMillis(); // millisecond from 1 JAN 1970
        Thread thread[] = new Thread[9];
        for (int i = 1; i < 10; i++) {
            int finalI = 1;

            thread[i-1] = new Thread(()-> { // 10 threads bana rhe

                System.out.println(factorial(finalI));//Variable used in Lambdaexpression should be final or effectively final (declared with final keyword & effectively final //wo variable lere jo change hora (koi thread badh me create hord) bcoz its final/effectively final har variable ke Liye correct value is captured

            });
            thread[i - 1].start();
            }
            for(Thread thread1: thread) {
                try {
                    thread1.join();
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }

            System.out.println("Total Time: "+ (System.currentTimeMillis()-startTime));// kitna ms Lage chalne me takes 9075ms 9s bcoz synchronously hori
            //10 thread sirf start hone ka time aaega pure operation(factorial) ka time nhi aaega
            //so make thread as array start all threads and join them again to wait sabhi threads ke khtm hone ka so then correct time will come 1019ms(time bach gya 1s bina multithreading ke 9s now 1s)

            //threads bhi ham create krre and task factorial nikalna bhi krre java make sure with executor framework that thread creation ka kaam wo dekh le we just need to write task logic // not reusing threads but in executor framework it will only do
        }

        private static long factorial(int num) {
                long result = 1;
                try {
                    Thread.sleep(1000); // sleep thread to show that factorial is a heavy computation task and will take time 1s
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
                return result;
            }
    }
