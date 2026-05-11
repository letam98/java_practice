package polymorphism;

public class ConstructroOveloading {
    ConstructroOveloading()
    {
        System.out.println("hello");
    }
    ConstructroOveloading(int num)
    {
        System.out.println("hello w" +num);
    }
}

class Main3{
    public static void main(String[] args) {
      new ConstructroOveloading();
      new ConstructroOveloading(12);

    }
}
