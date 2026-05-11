package recursion;

public class Print1toN {
    public static void main(String[] args) {
        int num=10;
        print1ton(num);
    }

    private static void print1ton(int num) {
        if (num == 0)
        {
            return;
        }
        print1ton(num - 1);
        System.out.print(num + " ");


    }
}
