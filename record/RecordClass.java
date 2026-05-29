package record;

record ALien1(int id,String name){
   public ALien1()
    {
        this(0,"");
    }

    public ALien1(int id,String name)
    {
        if (id == 0)
            throw new IllegalArgumentException("id cannot be zero");
        this.id=id;
        this.name=name;
    }
}
public class RecordClass {
    public static void main(String[] args) {
        ALien1 a=new ALien1(1,"ketan");
        ALien1 a1=new ALien1(1,"ketan");
        ALien1 a2=new ALien1();


        System.out.println(a.equals(a1));
        System.out.println(a2);
    }
}
