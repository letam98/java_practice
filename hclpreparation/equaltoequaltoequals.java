package hclpreparation;

public class equaltoequaltoequals {
    public static void main(String[] args) {
        String str="ketan";
        String str2="ketan";
        String str3=new String("ketan");
        String str4=str3.intern();
        System.out.println(str == str2);
        System.out.println(str.equals(str2));
        System.out.println(str2.equals(str3));
        System.out.println(str2 == str3);
        System.out.println(str3.equals(str4));
        System.out.println(str3 == str4);
        System.out.println(str2 == str4);
        System.out.println("\n"+ "below is integer");
        int data=20;
        int data1=30;
        System.out.println(data == data1);


        Integer a=20;
        Integer b=20;
        System.out.println(a == b);




    }
}
