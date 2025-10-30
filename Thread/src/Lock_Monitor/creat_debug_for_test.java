package Lock_Monitor;


//race- condition situation - i creat debug for  TEST

public class creat_debug_for_test {
    public static int counter1=0;

    public static void lock_Monitor1(){
            counter1++;
    }

    public static void Lock_Monitor2(){
         counter1++;
    }

    public static void Lock_Monitor3(){
        counter1++;
    }
    public static void Lock_Monitor4(){
        counter1++;
    }
    public static void Lock_Monitor5(){
        counter1++;
    }
    public static void Thread(){

        Thread Thread1=new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                lock_Monitor1();
            }

        });

        Thread Thread2=new Thread(()->{

            for (int i = 0; i < 100000; i++) {
                Lock_Monitor2();
            }

        });
        Thread Thread3=new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                Lock_Monitor3();
            }

        });
        Thread Thread4=new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                Lock_Monitor4();
            }

        });
        Thread Thread5=new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                Lock_Monitor5();
            }

        });

        Thread1.start();
        Thread2.start();
        Thread3.start();
        Thread4.start();
        Thread5.start();

        try {

            Thread1.join();
            Thread2.join();
            Thread3.join();
            Thread4.join();
            Thread5.join();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        System.out.println( "counter1 = "+counter1);

    }

    public static void main(String[] args) {

       Thread();
    }

}
