package exceptionhandling;

public class throwException {
    public static void main(String[] args) {
        try {
            int age=30;
if(age < 35)
{
    throw  new RuntimeException("not eligibale person");
}
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }


    }
}
