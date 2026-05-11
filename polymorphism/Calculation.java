package polymorphism;

public class Calculation {

    int add(int a,int b,int c)
    {
        return a+b;
    }
    double add(int a,int b,double c)
    {
        return a+b+c;
    }

    float add(float a,int b,float c)
    {
        return  a+b+c;
    }
}

class Main{

    public static void main(String[] args) {
        Calculation c=new Calculation();
        c.add(1,2,4) ; ///check calling method at the time compilation called as compile time poly
        System.out.println(c.add(1,2,4));
        System.out.println(c.add(1,2,10.0));
        System.out.println(c.add(1.1f,4,3.9f));


    }
}