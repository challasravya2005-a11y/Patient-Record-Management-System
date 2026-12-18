import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientDAO patientDAO = new PatientDAO();

        while (true) {
            System.out.println("\n=== Patient Record Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 5.");
                scanner.nextLine();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter patient name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter gender: ");
                    String gender = scanner.nextLine();

                    System.out.print("Enter disease: ");
                    String disease = scanner.nextLine();

                    Patient patient = new Patient(id, name, age, gender, disease);
                    patientDAO.addPatient(patient);
                    break;

                case 2:
                    patientDAO.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter patient ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();
                    patientDAO.searchPatient(searchId);
                    break;

                case 4:
                    System.out.print("Enter patient ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    patientDAO.deletePatient(deleteId);
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please select 1 to 5.");
            }
        }
    }
}
