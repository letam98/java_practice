package multithreading.THREADEXAMPLE;

import multithreading.MyThread;

public class MyTHreadK extends  Thread{
    @Override
    public void run() {
        System.out.println("Thread is Running......");
        for (int i=1;i<=5;i++)
        {
            try {
               Thread.sleep(5000);
            }catch (Exception e)
            {
              throw new RuntimeException(e);
            }
            System.out.println(i);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyTHreadK myTHreadK=new MyTHreadK();
        myTHreadK.start();
        myTHreadK.join();
        System.out.println("end");
    }
}
