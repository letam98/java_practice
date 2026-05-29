package hclpreparation;

class Person12{
    String name;
    Person12(String name)
    {
        this.name=name;
    }
}
public class StringBuilderPerson {

    public static void main(String[] args) {
StringBuilder sb=new StringBuilder("ketan");
StringBuilder sb1=new StringBuilder("ketan");

        System.out.println(sb.toString().equals(sb1.toString()));
        System.out.println(sb == sb1);


    }
}
