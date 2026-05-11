package multithreading.THREADEXAMPLE;

public class ThreadPrority extends Thread{
    @Override
    public void run() {
        for(int i=1;i<5;i++)
        {

            String a="";
            for(int j=1;j<10000;j++)
            {
                a += "a";

                System.out.println(Thread.currentThread().getName() + "Priority :" +Thread.currentThread().getPriority());
            }
        }
    }

    public static void main(String[] args) {
        ThreadPrority threadPrority=new ThreadPrority();
        ThreadPrority threadPrority1=new ThreadPrority();
        ThreadPrority threadPrority2=new ThreadPrority();
threadPrority.setPriority(Thread.MIN_PRIORITY);
threadPrority1.setPriority(Thread.NORM_PRIORITY);
threadPrority2.setPriority(Thread.MAX_PRIORITY);
        threadPrority.start();
        threadPrority1.start();
        threadPrority2.start();


    }
}
