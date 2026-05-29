package practicestream;

public class StringExample {
    public static void main(String[] args) {
        String str1="ketan";
        String str2="ketan";

        String str3=new String("ketan");
        String str4=str3.intern();

        System.out.println(str1.equals(str2));
        System.out.println(str1 == str2);

        System.out.println(str1.equals(str3));
        System.out.println(str1 == str3);

        System.out.println(str1 == str4);
        System.out.println(str1.equals(str4));

        System.out.println("primitive data type");
        int a=10;
        int b=10;

        System.out.println(a == b);


        Integer d=Integer.valueOf(1);
        Integer e=Integer.valueOf(1);

        System.out.println(d == e);

        Long f=Long.valueOf(200);
        Long g=Long.valueOf(200);

        System.out.println(f == g);







    }
}
