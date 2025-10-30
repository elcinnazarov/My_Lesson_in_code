package Example_Dedlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class dedlock_Exanple {

    private static final Lock lock1 = new ReentrantLock(true);
    private static final Lock lock2 = new ReentrantLock(true);


    public void worker1(){
        lock1.lock();
        System.out.println(" worker 1 lock");

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lock2.lock(); //bura catanda gozleyir cunki lock2 bloknalib

        lock1.unlock();
        lock2.unlock();


    }

    public void worker2(){
        lock2.lock();
        System.out.println(" worker 1 lock");

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lock1.lock(); // bura catanda gozleyir cunki lock1 worker 1 terfiden block olunub ve blokdan cixarilmayib

        lock2.unlock();
        lock1.unlock();
    }


// her iki teref gozlediyi ucun DEDLOCK yaranir.
}

 class main{

     public static void main(String[] args) {
          dedlock_Exanple dedlockExanple= new dedlock_Exanple();

          new Thread(dedlockExanple::worker1,"Worker1_test").start();
          new Thread(dedlockExanple::worker2,"Worker2_test").start();
     }


}