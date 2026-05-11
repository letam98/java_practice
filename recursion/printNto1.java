package recursion;

public class printNto1 {
    public static void main(String[] args) {
        int num=20;
        printNto12(num);
    }

    private static void printNto12(int num) {
        if(num == 0)
            return;
        System.out.print(" "+num);
        printNto12(num - 1);
    }
}
