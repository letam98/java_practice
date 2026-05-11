package multithreading.THREADEXAMPLE.ynchronized.locking;


import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockExample {

    private int balance = 1_000_000;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    // ✅ READ OPERATION (Multiple threads allowed)
    public void checkBalance() {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()
                    + " reading balance: " + balance);
            Thread.sleep(500); // simulate delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.readLock().unlock();
        }
    }

    // ✅ WRITE OPERATION (Only one thread allowed)
    public void withdraw(int amount) {
        lock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()
                    + " attempting to withdraw: " + amount);

            if (balance >= amount) {
                Thread.sleep(1000); // simulate processing
                balance -= amount;
                System.out.println(Thread.currentThread().getName()
                        + " withdrawal successful. Remaining balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName()
                        + " insufficient balance!");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }

    public static void main(String[] args) {

        ReadWriteLockExample account = new ReadWriteLockExample();

        // ✅ Multiple READ threads
        Thread r1 = new Thread(account::checkBalance, "Reader-1");
        Thread r2 = new Thread(account::checkBalance, "Reader-2");
        Thread r3 = new Thread(account::checkBalance, "Reader-3");

        // ✅ WRITE threads
        Thread w1 = new Thread(() -> account.withdraw(50_000), "Writer-1");
        Thread w2 = new Thread(() -> account.withdraw(70_000), "Writer-2");

        r1.start();
        r2.start();
        r3.start();

        w1.start();
        w2.start();
    }
}
