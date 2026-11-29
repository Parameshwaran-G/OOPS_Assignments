import java.util.Scanner;

class Employee {
    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    double calculateBonus() {
        return 0.0;
    }

    double calculateBonus(double amount) {
        return 0.0;
    }

    double getBaseAmount() {
        return 0.0;
    }
}

class TechnicalEmployee extends Employee {
    double basicSalary;
    int rating;

    TechnicalEmployee(String employeeName, double basicSalary, int rating) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.rating = rating;
    }

    @Override
    double calculateBonus() {
        return basicSalary * rating * 2 / 100;
    }

    // Overloaded method
    double calculateBonus(double salary, int employeeRating) {
        return salary * employeeRating * 2 / 100;
    }

    @Override
    double getBaseAmount() {
        return basicSalary;
    }
}

class SalesEmployee extends Employee {
    double salesAmount;

    SalesEmployee(String employeeName, double salesAmount) {
        super(employeeName);
        this.salesAmount = salesAmount;
    }

    @Override
    double calculateBonus() {
        return salesAmount * 3 / 100;
    }

    // Overloaded method: 3% of the supplied amount
    @Override
    double calculateBonus(double amount) {
        return amount * 3 / 100;
    }

    @Override
    double getBaseAmount() {
        return salesAmount;
    }
}

public class BonusCalculationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int employeeType = sc.nextInt();

        Employee emp;

        if (employeeType == 1) {
            String name = sc.next();
            double basicSalary = sc.nextDouble();
            int rating = sc.nextInt();
            emp = new TechnicalEmployee(name, basicSalary, rating);
        } else {
            String name = sc.next();
            double salesAmount = sc.nextDouble();
            emp = new SalesEmployee(name, salesAmount);
        }

        double bonus = emp.calculateBonus(); 
        double total = emp.getBaseAmount() + bonus;

        System.out.println("Employee Name: " + emp.employeeName);
        System.out.printf("Bonus: %.2f%n", bonus);
        System.out.printf("Total Earnings: %.2f%n", total);

        sc.close();
    }
}