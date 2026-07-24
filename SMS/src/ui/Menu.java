package ui;

import java.util.Scanner;

import model.Student;
import service.StudentService;

public class Menu {

    Scanner sc = new Scanner(System.in);
    StudentService service = new StudentService();

    public void showMenu() {

        while (true) {

            System.out.println("\n========================================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n----- Add Student -----");

                    System.out.print("Enter ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender : ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Department : ");
                    String department = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone : ");
                    String phone = sc.nextLine();

                    System.out.print("Enter CGPA : ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student student = new Student(
                            id,
                            name,
                            age,
                            gender,
                            department,
                            email,
                            phone,
                            cgpa);

                    service.addStudent(student);

                    break;

                case 2:

                    System.out.println("\n----- Student List -----");

                    service.viewAllStudents();

                    break;

                case 3:

    System.out.println("1. Search by ID");
    System.out.println("2. Search by Name");

    int option = sc.nextInt();
    sc.nextLine();

    if(option == 1){

        System.out.print("Enter Student ID : ");
        int id1 = sc.nextInt();

        service.searchStudentById(id1);

    } else if(option == 2){

        System.out.print("Enter Student Name : ");
        String name1 = sc.nextLine();

        service.searchStudentByName(name1);

    } else{

        System.out.println("Invalid Option");

    }

    break;

                case 4:

                    System.out.println("\n----- Update Student -----");

                    System.out.print("Enter Student ID : ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter New Age : ");
                    int updateAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Gender : ");
                    String updateGender = sc.nextLine();

                    System.out.print("Enter New Department : ");
                    String updateDepartment = sc.nextLine();

                    System.out.print("Enter New Email : ");
                    String updateEmail = sc.nextLine();

                    System.out.print("Enter New Phone : ");
                    String updatePhone = sc.nextLine();

                    System.out.print("Enter New CGPA : ");
                    double updateCgpa = sc.nextDouble();
                    sc.nextLine();

                    Student updatedStudent = new Student(
                            updateId,
                            updateName,
                            updateAge,
                            updateGender,
                            updateDepartment,
                            updateEmail,
                            updatePhone,
                            updateCgpa);

                    service.updateStudent(updatedStudent);

                    break;

                case 5:

                    System.out.print("Enter Student ID to Delete : ");
                    int deleteId = sc.nextInt();

                    service.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("\n========================================");
                    System.out.println("Thank You for using Student Management System.");
                    System.out.println("========================================");

                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice! Please try again.");
                    case 7:

    System.out.println("1. Sort by Name");
    System.out.println("2. Sort by CGPA");

    int option1 = sc.nextInt();

    if(option1 == 1){

        service.sortByName();

    }else if(option1 == 2){

        service.sortByCGPA();

    }else{

        System.out.println("Invalid Choice");

    }

    break;
            }
        }
    }
}