class Emp{
    double salary;

    // Constructor to set salary
    Emp(double salary) {
        this.salary = salary;
    }

    // Method to display salary
    void displaySalary() {
        System.out.println("Salary: " + salary);
    }
}

class PermanentEmployee extends Emp {

    PermanentEmployee(double salary) {
        super(salary);
    }

    void calculateBonus() {
        double bonus = salary * 0.10;
        int bonusInt = (int) bonus;   // Type casting to integer
        System.out.println("Bonus (10%): " + bonusInt);
    }
}

public class EMPsys{
    public static void main(String[] args) {

        PermanentEmployee emp = new PermanentEmployee(50000);

        emp.displaySalary();
        emp.calculateBonus();
    }
}