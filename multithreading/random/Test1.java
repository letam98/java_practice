package multithreading.random;


class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println(getName() + " start");
        MyThread thread=new MyThread();
        thread.start();

        System.out.println(getName() + " end");


    }
}
public class Test1 {
    public static void main(String[] args) {
        MyThread thread=new MyThread();
        thread.start();
    }
}
