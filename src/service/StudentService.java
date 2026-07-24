package service;

import dao.StudentDAO;
import model.Student;

public class StudentService {
    public void sortByCGPA() {
    dao.sortByCGPA();
}
    public void sortByName() {
    dao.sortByName();
}

    StudentDAO dao = new StudentDAO();

    // ================= ADD STUDENT =================//

    public void addStudent(Student student) {

        if (student.getId() <= 0) {
            System.out.println("❌ Invalid Student ID!");
            return;
        }

        if (student.getName().trim().isEmpty()) {
            System.out.println("❌ Student Name Cannot Be Empty!");
            return;
        }

        if (student.getAge() < 18 || student.getAge() > 100) {
            System.out.println("❌ Invalid Age!");
            return;
        }

        if (!student.getGender().equalsIgnoreCase("Male")
                && !student.getGender().equalsIgnoreCase("Female")) {

            System.out.println("❌ Gender Should Be Male or Female!");
            return;
        }

        if (!student.getEmail().contains("@")
                || !student.getEmail().contains(".")) {

            System.out.println("❌ Invalid Email Address!");
            return;
        }

        if (student.getPhone().length() != 10) {
            System.out.println("❌ Phone Number Must Contain 10 Digits!");
            return;
        }

        if (student.getCgpa() < 0 || student.getCgpa() > 10) {
            System.out.println("❌ Invalid CGPA!");
            return;
        }

        dao.addStudent(student);
    }

    // ================= VIEW ALL STUDENTS =================//

    public void viewAllStudents() {
        dao.viewAllStudents();
    }

    // ================= SEARCH BY ID =================

    public void searchStudentById(int id) {
        dao.searchStudentById(id);
    }

    // ================= SEARCH BY NAME =================

    public void searchStudentByName(String name) {
        dao.searchStudentByName(name);
    }

    // ================= UPDATE STUDENT =================

    public void updateStudent(Student student) {

        if (student.getCgpa() < 0 || student.getCgpa() > 10) {
            System.out.println("❌ Invalid CGPA!");
            return;
        }

        dao.updateStudent(student);
    }

    // ================= DELETE STUDENT =================

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    // ================= DASHBOARD =================

    public void showDashboard() {
        dao.showDashboard();
    }

}