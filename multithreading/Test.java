package multithreading;

public class Test {
    public static void main(String[] args) {
//        System.out.println("Hello World");
//        System.out.println(Thread.currentThread().getName());

        Word word=new Word();
        word.start();
        for (int i=1;i<10;i++)
        {
            System.out.println("kkkkkkkkkkkkkkkkkkkkkkkHello");
        }

        System.out.println("Reached loop");


//unreachable statment
//        for (; ;)
//        {
//            System.out.println("Hello");
//        }
    }
}
