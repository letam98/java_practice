package multithreading.THREADEXAMPLE.ynchronized;

import multithreading.THREADEXAMPLE.ynchronized.Counter;
import multithreading.THREADEXAMPLE.ynchronized.CounterConstructor;

public class CounterThreadSync {

    public static void main(String[] args) throws InterruptedException {
        Counter counter=new Counter();
        CounterConstructor counterConstructor=new CounterConstructor(counter);
        CounterConstructor counterConstructor1=new CounterConstructor(counter);

        counterConstructor.start();
        counterConstructor1.start();

        counterConstructor.join();
        counterConstructor1.join();

        System.out.println(counter.getCount());



    }
}
