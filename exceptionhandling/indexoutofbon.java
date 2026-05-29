package exceptionhandling;

public class indexoutofbon {
    public static void main(String[] args) {


        try {
            int a[] = new int[2];
            System.out.println("access element : " + a[4]);
        }catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
        }

        System.out.println("out of the box");

    }
}
