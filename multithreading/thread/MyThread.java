package multithreading.thread;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyThread {
    public static void main(String[] args) {
        CountDownLatch cd1=new CountDownLatch(5);
        CountDownLatch cd2=new CountDownLatch(5);
        CountDownLatch cd3=new CountDownLatch(5);
        CountDownLatch cd4=new CountDownLatch(5);
        CountDownLatch cd5=new CountDownLatch(5);

        ExecutorService es= Executors.newFixedThreadPool(2);
        System.out.println("Starting");

        es.execute(new MeraThread("A",cd1));
        es.execute(new MeraThread("B",cd2));
        es.execute(new MeraThread("C",cd3));
        es.execute(new MeraThread("D",cd4));
        es.execute(new MeraThread("E",cd5));

        try {
cd1.await();
cd2.await();
cd3.await();
cd4.await();
cd5.await();
        }catch (InterruptedException e)
        {
            System.out.println(e);
        }

es.shutdown();
        System.out.println("done");

    }
}

class MeraThread extends Thread{

    String message;
    CountDownLatch lack;

    MeraThread(String message,CountDownLatch lack)
    {
        this.message=message;
        this.lack=lack;
        new Thread(this);
    }

    @Override
    public void run() {
        for(int i=1;i<5;i++)
        {
            System.out.println(message +": "  +i);
            lack.countDown();
        }
    }
}
