import java.util.*;

class Patient {
    String id;
    String name;
    int age;
    String gender;
    String disease;

    public Patient(String id, String name, int age, String gender, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Gender: " + gender + ", Disease: " + disease;
    }
}

class Doctor {
    String id;
    String name;
    String specialization;
    String degree;

    public Doctor(String id, String name, String specialization, String degree) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.degree = degree;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Specialization: " + specialization + ", Degree: " + degree;
    }
}

public class HospitalManagement {
    static List<Patient> patients = new ArrayList<>();
    static List<Doctor> doctors = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addPatient() {
        System.out.print("Enter patient ID: ");
        String id = sc.next();
        System.out.print("Enter patient name: ");
        String name = sc.next();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter gender (M/F): ");
        String gender = sc.next();
        System.out.print("Enter disease: ");
        String disease = sc.next();
        patients.add(new Patient(id, name, age, gender, disease));
        System.out.println("Patient added successfully.");
    }

    public static void addDoctor() {
        System.out.print("Enter doctor ID: ");
        String id = sc.next();
        System.out.print("Enter doctor name: ");
        String name = sc.next();
        System.out.print("Enter specialization: ");
        String specialization = sc.next();
        System.out.print("Enter degree: ");
        String degree = sc.next();
        doctors.add(new Doctor(id, name, specialization, degree));
        System.out.println("Doctor added successfully.");
    }

    public static void viewPatients() {
        if (patients.isEmpty())
            System.out.println("No patients found.");
        else {
            System.out.println("List of Patients:");
            for (Patient p : patients)
                System.out.println(p);
        }
    }

    public static void viewDoctors() {
        if (doctors.isEmpty())
            System.out.println("No doctors found.");
        else {
            System.out.println("List of Doctors:");
            for (Doctor d : doctors)
                System.out.println(d);
        }
    }

    public static void searchPatientById() {
        System.out.print("Enter patient ID to search: ");
        String id = sc.next();
        for (Patient p : patients) {
            if (p.id.equals(id)) {
                System.out.println(p);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    public static void searchDoctorById() {
        System.out.print("Enter doctor ID to search: ");
        String id = sc.next();
        for (Doctor d : doctors) {
            if (d.id.equals(id)) {
                System.out.println(d);
                return;
            }
        }
        System.out.println("Doctor not found.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. View All Patients");
            System.out.println("4. View All Doctors");
            System.out.println("5. Search Patient by ID");
            System.out.println("6. Search Doctor by ID");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1: addPatient(); break;
                case 2: addDoctor(); break;
                case 3: viewPatients(); break;
                case 4: viewDoctors(); break;
                case 5: searchPatientById(); break;
                case 6: searchDoctorById(); break;
                case 7: System.out.println("Exiting program."); return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
