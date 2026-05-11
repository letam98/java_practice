package multithreading.THREADEXAMPLE.ynchronized.locking;

        import java.util.concurrent.TimeUnit;
        import java.util.concurrent.locks.Lock;
        import java.util.concurrent.locks.ReentrantLock;

public class LockingExample {

    private final Lock lock = new ReentrantLock();
    private int balance = 1_000_000;

    public void withdraw(int amount) {

        String name = Thread.currentThread().getName();
        System.out.println(name + " attempting to withdraw " + amount);

        try {
            // Try to acquire lock within timeout
            if (lock.tryLock(100, TimeUnit.MILLISECONDS)) {
                try {
                    if (balance >= amount) {
                        System.out.println(name + " processing withdrawal...");
                        Thread.sleep(1000); // simulate processing
                        balance -= amount;
                        System.out.println(name + " withdrawal successful. Remaining balance: " + balance);
                    } else {
                        System.out.println(name + " insufficient balance!");
                    }
                } finally {
                    lock.unlock();
                    System.out.println(name + " released lock");
                }
            } else {
                System.out.println(name + " could not acquire lock, will try later");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(name + " was interrupted");
        }
    }

    public static void main(String[] args) {

        // ✅ SINGLE shared object
        LockingExample account = new LockingExample();

        Thread t1 = new Thread(() -> account.withdraw(500), "Thread-1");
        Thread t2 = new Thread(() -> account.withdraw(10_000), "Thread-2");
        Thread t3 = new Thread(() -> account.withdraw(60_000), "Thread-3");
        Thread t4 = new Thread(() -> account.withdraw(70_000), "Thread-4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}