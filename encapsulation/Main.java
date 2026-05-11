package encapsulation;

public class Main {
    public static void main(String[] args) {

//Company c=new Company();

//Company c1=new Company();
//c.setName("kurla");
//c.setCity("delhi");
Company c=new Company("kerala","mumbai");
        c=new Company("delhi","delhi");

       Employee e=new Employee("jkl","lmn",c);
        System.out.println(e);
        e=new Employee("jkl","lmn",c);
        System.out.println(e);


    }
}
