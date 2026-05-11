package inheritance;

public class Parent {

    int number=10;

    void eyesColor()
    {
        System.out.println("eyes color are blue");
    }
}

class Child extends Parent{

}

class Main{
    public static void main(String[] args) {
        Child c=new Child();
        c.eyesColor();
        System.out.println(c.number);
    }
}
