package polymorphism;

class A{
   protected Object a()
    {
        return null;
    }
}
class  B1 extends A{
    @Override
   public String a() {
        return null;
    }
}
public class Covariant {
}
