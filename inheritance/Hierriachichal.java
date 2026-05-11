package inheritance;

class Salary{
    void salary()
    {
        System.out.println("salary of employee");
    }

    void salaryStru2()
    {
        System.out.println("salary strcut2");
    }
}

class HR extends  Salary{
    int salary=30000;
    @Override
    void salary() {
        System.out.println("HR salary is");    }

    void salaryStru()
    {
        System.out.println("salary structure is");
    }
}

class Developer1 extends Salary{
    @Override
    void salary() {
        System.out.println("developer salary");

    }

    void workdDe()
    {
        System.out.println("developer working");
    }
}
public class Hierriachichal {
    public static void main(String[] args) {
        Salary s=new Salary();
        s.salary();


        HR j=new HR();
        j.salary();
        j.salaryStru();
        j.salaryStru2();

        Developer1 d=new Developer1();
        d.salary();
        d.workdDe();
        d.salaryStru2();


    }
}
