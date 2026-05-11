package inheritance;


class ProjectManager{

    void proWork()
    {
        System.out.println("project manager working");
    }
}

class Manager extends ProjectManager{
    @Override
    void proWork() {
        System.out.println("manager is working");
    }

    void task()
    {
        System.out.println("manager assign taks to developer");
    }
}

class Developer extends Manager{
    void work()
    {
        System.out.println("developer working on taks");
    }
}
public class MultilevelleInhertiance {
    public static void main(String[] args) {
Developer d=new Developer();
d.work();
d.task();
d.proWork();

        System.out.println("Manager working");
        Manager m=new Manager();
        m.task();
        m.proWork();


        System.out.println("Project working");
        ProjectManager m1=new ProjectManager();
        m.proWork();

    }
}
