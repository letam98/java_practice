package hclpreparation;

public class Person {
    String name;
    Person(String name)
    {
        this.name=name;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj) return true;
        if(!(obj instanceof Person)) return false;
         Person p=(Person) obj;
         return this.name.equals(p.name);
    }
}

class Main{
    public static void main(String[] args) {
        Person p=new Person("ketan");
        Person p1=new Person("ketan");



        System.out.println(p == p1);
        System.out.println(p.equals(p1));


    }
}
