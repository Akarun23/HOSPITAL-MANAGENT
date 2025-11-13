import java.util.*;

class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }
}

class Appointment {
    int id;
    Patient patient;
    Doctor doctor;
    String date;

    Appointment(int id, Patient patient, Doctor doctor, String date) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }
}

public class hospital {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        // Add some default doctors
        doctors.add(new Doctor(1, "Dr. Mehta", "Cardiology"));
        doctors.add(new Doctor(2, "Dr. Sharma", "Dermatology"));
        doctors.add(new Doctor(3, "Dr. Verma", "Neurology"));

        int choice;
        do {
            System.out.println("\n=== HOSPITAL APPOINTMENT BOOKING SYSTEM ===");
            System.out.println("1. Register Patient");
            System.out.println("2. View Doctors");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> viewDoctors();
                case 3 -> bookAppointment();
                case 4 -> viewAppointments();
                case 5 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);
    }

    static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        patients.add(new Patient(id, name, age));
        System.out.println("✅ Patient Registered Successfully!");
    }

    static void viewDoctors() {
        System.out.println("\n--- List of Doctors ---");
        for (Doctor d : doctors) {
            System.out.println("ID: " + d.id + ", Name: " + d.name + ", Specialization: " + d.specialization);
        }
    }

    static void bookAppointment() {
        if (patients.isEmpty()) {
            System.out.println("⚠️ No patients registered yet!");
            return;
        }

        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();
        sc.nextLine();
        Patient p = findPatient(pid);
        if (p == null) {
            System.out.println("❌ Patient not found!");
            return;
        }

        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        sc.nextLine();
        Doctor d = findDoctor(did);
        if (d == null) {
            System.out.println("❌ Doctor not found!");
            return;
        }

        System.out.print("Enter Appointment Date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        appointments.add(new Appointment(id, p, d, date));
        System.out.println("✅ Appointment Booked Successfully!");
    }

    static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("⚠️ No Appointments Found!");
            return;
        }
        System.out.println("\n--- Appointment List ---");
        for (Appointment a : appointments) {
            System.out.println("Appointment ID: " + a.id + ", Patient: " + a.patient.name +
                    ", Doctor: " + a.doctor.name + " (" + a.doctor.specialization + "), Date: " + a.date);
        }
    }

    static Patient findPatient(int id) {
        for (Patient p : patients) {
            if (p.id == id)
                return p;
        }
        return null;
    }

    static Doctor findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.id == id)
                return d;
        }
        return null;
    }
}
