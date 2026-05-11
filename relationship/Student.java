package relationship;
class Address{

    String city;
    String pinCode;

    Address(String city,String pinCode)
    {
        this.city=city;
        this.pinCode=pinCode;
    }

    void setAddress()
    {
        System.out.println("address is id +" + city + "pincode is "+pinCode);
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", pinCode='" + pinCode + '\'' +
                '}';
    }
}
public class Student {
    String studName;
    Address add=new Address("pune","422206");

    @Override
    public String toString() {
        return "Student{" +
                "studName='" + studName + '\'' +
                ", add=" + add +
                '}';
    }
}

class Main{
    public static void main(String[] args) {
        Student s=new Student();
        s.studName="manoj";
        System.out.println(s);
    }
}