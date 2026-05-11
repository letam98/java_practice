package polymorphism;

public class Main1 {
    public static void main(String[] args) {
        System.out.println("Hello world");
        Main1 m=new Main1();
        m.main(23);
        m.main(new int[]{32,4,32,1,12});
    }

    public static void main(int data) {
        System.out.println("worlds2"+data);
    }

    public static void main(int[] data) {
        System.out.println("worlds2"+data);
    }
}
