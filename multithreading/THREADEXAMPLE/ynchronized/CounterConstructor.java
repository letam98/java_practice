package multithreading.THREADEXAMPLE.ynchronized;

import multithreading.THREADEXAMPLE.ynchronized.Counter;

public class CounterConstructor extends Thread{

    private Counter counter;

    CounterConstructor(Counter counter)
    {
        this.counter=counter;
    }

    @Override
    public void run() {
        for (int i=1;i<=1000;i++)
        {
counter.increament();        }
    }
}
