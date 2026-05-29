package practicestream.map;

import java.util.Objects;

public class Emp {
    String name;
    String id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Emp(String name, String id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                '}';
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (!(obj instanceof Emp emp)) return false;
//        return this.name.equals(emp.name) && this.id.equals(emp.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return name.hashCode() + id.hashCode();
//    }


    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof Emp))
        {
            return  false;
        }
        Emp e = (Emp) obj;
        return this.name.equals(e.getName()) || this.id.equals(e.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id,this.name);
    }
}
