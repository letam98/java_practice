package multithreading.lambda;

public class LambdaExpression {
    public static void main(String[] args) {
        Runnable r=new Runnable() {
            @Override
            public void run() {
                System.out.println("hello world");
            }
        };
        Thread thread=new Thread(r);
        thread.start();

        Runnable r1 = () ->{
            System.out.println("hello world-----=-");
        };

        Thread t2=new Thread(r1);
        t2.start();

    }
}
