package relationship;

public class PrinterUsesARelationship {

    void printOutDoc()
    {
        System.out.println("printing document");
    }
}

class Work
{
    void doWork()
    {
        PrinterUsesARelationship a=new PrinterUsesARelationship();
        a.printOutDoc();
    }
}

class Main1{
    public static void main(String[] args) {
        Work w=new Work();
        w.doWork();
    }
}
