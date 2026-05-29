package record;

import java.util.Objects;

class Alien{
    private final   int id;
   private final String name;

    Alien(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }



    @Override
   public boolean equals(Object obj)
    {
        if(this == obj) return true;

        if(!(obj instanceof Alien)) return false;

        Alien a=(Alien)  obj;

        return id == a.id && Objects.equals(name,name);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id,name);
    }
}
public class ProgramAlein {
    public static void main(String[] args) {
        Alien a=new Alien(1,"ketan");
        Alien a1=new Alien(1,"ketan");

        System.out.println(a.equals(a1));
    }
}
