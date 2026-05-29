package hclpreparation;
class A{
    static {
        System.out.println("hello world");
    }
    A()
    {
        System.out.println("ketan kanoje");
    }
}
public class staticwithoutput {
    public static void main(String[] args) {
        A a=new A();
    }
}
