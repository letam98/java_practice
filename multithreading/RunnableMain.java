package multithreading;

public class RunnableMain {
    public static void main(String[] args) {
        WordRunnable wordRunnable=new WordRunnable();
        Thread thread=new Thread(wordRunnable);
        thread.start();
    }
}
