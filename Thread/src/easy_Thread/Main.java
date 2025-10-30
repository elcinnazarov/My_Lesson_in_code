package easy_Thread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    public static void main(String[] args)  {
        workerThread1 workerThread1=new workerThread1();
        workwerThread_2 workwerThread2= new workwerThread_2();
        System.out.println(" hello word");

        workerThread1.start();
        workwerThread2.start();

        try {
            workerThread1.join();
            workwerThread2.join();


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
class workerThread1 extends Thread{


    @Override
    public void run(){
        for (int i = 0; i < 100; i++) {
            Contanier.Contanier();
            System.out.println("Thread 1 a =" + Contanier.a);

        }

    }


}
class workwerThread_2 extends Thread{
    @Override
    public void run(){
        for (int i = 0; i < 100; i++) {
            Contanier.Contanier();
            System.out.println("Thread 2 a =" + Contanier.a);

        }
    }


}

class Contanier{

   private static Lock lock =new ReentrantLock(true);

    public static int a=0;

    public  static void Contanier(){
        lock.lock(); //  Lock the door because the thread want come in.
        a+=1;
        lock.unlock();// unLock the door because the thread is waiting .
    }
}