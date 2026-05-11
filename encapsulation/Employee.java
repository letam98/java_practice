package encapsulation;

public class Employee extends Company {

    private String empName;
    private String empCity;

   private final Company company;

    public Employee(String empName, String empCity,
                  Company c) {
        this.empName = empName;
        this.empCity = empCity;
        this.company=c;
    }

    public String getEmpName() {
        return empName;
    }

    public String getEmpCity() {
        return empCity;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empName='" + empName + '\'' +
                ", empCity='" + empCity + '\'' +
                ", companyName='" + company + '\'' +

                '}';
    }
}