class Employee {
    String name;
    void calculateSalary(){
        System.out.println("Calculating salary for " + name);
    }
}
class FullTimeEmployee extends Employee {
    double bonus = 5000.0;
    @Override
    void calculateSalary() {
        super.calculateSalary();
        double salary = 67000 + bonus;
        System.out.println("Full Time salary: " + salary);
    }
}
class PartTimeEmployee extends Employee {
    void calculateSalary() {
        super.calculateSalary();
        int hours = 70;
        double ratePerHour = 900;
        double salary = hours * ratePerHour;
        System.out.println(name + " Part Time salary: " + salary);
    }
    }
public class EmployeeSalary {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee();
        emp1.name = "Keerthu";
        emp1.calculateSalary();
        Employee emp2 = new PartTimeEmployee();
        emp2.name = "Tamil";
        emp2.calculateSalary();
        
    }
    
}
