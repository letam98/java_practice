package multithreading.THREADEXAMPLE;

public class YieldThread extends Thread{
    @Override
    public void run() {
        for (int i=1;i<5;i++)
        {
            System.out.println(Thread.currentThread().getName() + "is running....");
   Thread.yield();
        }
    }

    public static void main(String[] args) {
        YieldThread thread=new YieldThread();
        YieldThread thread1=new YieldThread();

        thread.start();
        thread1.start();

    }
}
