import java.util.Scanner;

abstract class Doctor {
    double consultationCharge;

    Doctor(double consultationCharge) {
        this.consultationCharge = consultationCharge;
    }

    abstract String getDoctorType();

    // Base implementation: only the consultation charge
    double calculateTotalBill(double testCharges) {
        return consultationCharge;
    }
}

class GeneralPhysician extends Doctor {

    GeneralPhysician() {
        super(500.0);
    }

    @Override
    String getDoctorType() {
        return "General Physician";
    }
}

class Specialist extends Doctor {

    Specialist() {
        super(1000.0);
    }

    @Override
    String getDoctorType() {
        return "Specialist";
    }
}

class EmergencyDoctor extends Doctor {

    EmergencyDoctor() {
        super(1500.0);
    }

    @Override
    String getDoctorType() {
        return "Emergency Doctor";
    }

    // Emergency billing includes test charges
    @Override
    double calculateTotalBill(double testCharges) {
        return consultationCharge + testCharges;
    }
}

public class HostalBillingSystem {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int doctorType = sc.nextInt();
            double testCharges = sc.nextDouble();

            Doctor doctor; // base class reference -> runtime polymorphism

            if (doctorType == 1) {
                doctor = new GeneralPhysician();
            } else if (doctorType == 2) {
                doctor = new Specialist();
            } else {
                doctor = new EmergencyDoctor();
            }

            System.out.println("Doctor Type: " + doctor.getDoctorType());
            System.out.printf("Consultation Charge: %.2f%n", doctor.consultationCharge);
            System.out.printf("Test Charges: %.2f%n", testCharges);
            System.out.printf("Total Bill: %.2f%n", doctor.calculateTotalBill(testCharges));
        }
    }
}