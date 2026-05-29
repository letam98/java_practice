package multithreading.THREADEXAMPLE.deadlock;

/**
 * PEN resource
 */
class Pen {

    // synchronized → lock on Pen object
    public  void writeWithPenAndPaper(Paper paper) {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName()
                    + " holds PEN and is trying to get PAPER");
        }

        try {
            Thread.sleep(100); // simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
synchronized (this) {
    paper.finishWriting(); // waits for Paper's lock
}
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName()
                + " finished writing with PEN");
    }
}

/**
 * PAPER resource
 */
class Paper {

    // synchronized → lock on Paper object
    public void writeWithPenAndPaper(Pen pen) {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName()
                    + " holds PAPER and is trying to get PEN");
        }

        try {
            Thread.sleep(100); // simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        synchronized (this) {
            pen.finishWriting();
        }// waits for Pen's lock
    }

    public  void finishWriting() {
        System.out.println(Thread.currentThread().getName()
                + " finished writing with PAPER");
    }
}

/**
 * MAIN class
 */
public class Main {

    public static void main(String[] args) {

        Pen pen = new Pen();
        Paper paper = new Paper();

        // Thread 1: holds PEN, waits for PAPER
        Thread t1 = new Thread(() -> {
            pen.writeWithPenAndPaper(paper);
        }, "Thread-1");

        // Thread 2: holds PAPER, waits for PEN
        Thread t2 = new Thread(() -> {
            paper.writeWithPenAndPaper(pen);
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}