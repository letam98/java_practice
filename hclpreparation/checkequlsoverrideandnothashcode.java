package hclpreparation;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

class Empplyee{
    int id;
    String name;

    public Empplyee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj)
    {

        if(this == obj) return true;

        if(obj instanceof Empplyee) return true;

        Empplyee e=(Empplyee) obj;

        return this.id == e.id;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id);
    }
}

public class checkequlsoverrideandnothashcode {
    public static void main(String[] args) {
        Empplyee e1=new Empplyee(1,"ketan");
        Empplyee e2=new Empplyee(1,"ketan");

        System.out.println("e1 hashCode: " + e1.hashCode());
        System.out.println("e2 hashCode: " + e2.hashCode());

        System.out.println(e1.equals(e2));

        Set<Empplyee> set =new LinkedHashSet<>();
        set.add(e1);
        set.add(e2);

        System.out.println(set.size());


    }
}
