package practicestream.groupBy.advanced;

class Employee1 {

    private String name;
    private String department;
    private double salary;
    private String gender;   // ✅ added

    public Employee1(String name, String department, double salary, String gender) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.gender = gender;
    }

    // getters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public String getGender() { return gender; }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary + " - " + gender;
    }
}
