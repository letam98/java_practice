package inheritance;

public interface Animal {

    void eating();
    default void eat()
    {

    }

    static void run()
    {

    }
}

class Animals implements Animal{

    @Override
    public void eating() {

    }


}
