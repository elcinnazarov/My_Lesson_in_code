package Atomic_Variable;

import java.util.concurrent.atomic.AtomicInteger;



public class Atomic_Variable {

    public  static AtomicInteger counter= new AtomicInteger(0);


    Thread Thread1=new Thread(()->{
        for (int i = 0; i < 100000; i++) {

            counter.incrementAndGet();
        }

    });

    Thread Thread2=new Thread(()->{

        for (int i = 0; i < 100000; i++) {
           counter.incrementAndGet();
        }

    });
    Thread Thread3=new Thread(()->{
        for (int i = 0; i < 100000; i++) {
           counter.incrementAndGet();
        }

    });
    Thread Thread4=new Thread(()->{
        for (int i = 0; i < 100000; i++) {
            counter.incrementAndGet();
        }

    });
    Thread Thread5=new Thread(()->{
        for (int i = 0; i < 100000; i++) {
          counter.incrementAndGet();
        }

    });
    public static void main(String[] args) {
        Atomic_Variable  Atomic_Variable= new Atomic_Variable();

        Atomic_Variable.Thread1.start();
        Atomic_Variable.Thread2.start();
        Atomic_Variable.Thread3.start();
        Atomic_Variable.Thread4.start();
        Atomic_Variable.Thread5.start();

        try {

            Atomic_Variable.Thread1.join();
            Atomic_Variable.Thread2.join();
            Atomic_Variable.Thread3.join();
            Atomic_Variable.Thread4.join();
            Atomic_Variable.Thread5.join();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Atmic Variable= "+counter.get());
    }

}

