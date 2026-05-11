package polymorphism;

class A1{
    void A1()
    {
        System.out.println("Run A1 method");
    }
}

class B extends A1{
    void A1() {
        System.out.println("working B");
    }
}
public class RunttimePolymorphism {

    public static void main(String[] args) {
        A1 b =new B();
        b.A1();

    }
}
