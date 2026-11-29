import java.util.Scanner;

abstract class Course {
    double courseFee;

    Course(double courseFee) {
        this.courseFee = courseFee;
    }

    abstract double calculateDiscount();

    abstract String getCourseType();

    // Concrete method
    double calculateFinalFee() {
        return courseFee - calculateDiscount();
    }
}

class ProgrammingCourse extends Course {

    ProgrammingCourse(double courseFee) {
        super(courseFee);
    }

    @Override
    double calculateDiscount() {
        return courseFee * 10 / 100;
    }

    @Override
    String getCourseType() {
        return "Programming";
    }
}

class DataScienceCourse extends Course {

    DataScienceCourse(double courseFee) {
        super(courseFee);
    }

    @Override
    double calculateDiscount() {
        return courseFee * 15 / 100;
    }

    @Override
    String getCourseType() {
        return "Data Science";
    }
}

class CloudCourse extends Course {

    CloudCourse(double courseFee) {
        super(courseFee);
    }

    @Override
    double calculateDiscount() {
        return courseFee * 5 / 100;
    }

    @Override
    String getCourseType() {
        return "Cloud";
    }
}

public class FeeCalculationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int courseType = sc.nextInt();
        double courseFee = sc.nextDouble();

        Course course; // base class reference -> runtime polymorphism

        if (courseType == 1) {
            course = new ProgrammingCourse(courseFee);
        } else if (courseType == 2) {
            course = new DataScienceCourse(courseFee);
        } else {
            course = new CloudCourse(courseFee);
        }

        System.out.println("Course Type: " + course.getCourseType());
        System.out.printf("Discount: %.2f%n", course.calculateDiscount());
        System.out.printf("Final Fee: %.2f%n", course.calculateFinalFee());

        sc.close();
    }
}