package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import database.DatabaseConnection;
import model.Student;

public class StudentDAO {
    public void sortByCGPA() {

    String query = "SELECT * FROM Student ORDER BY cgpa DESC";

    try {

        Connection con = DatabaseConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== STUDENTS SORTED BY CGPA =====");

        while (rs.next()) {

            System.out.println("------------------------------------");
            System.out.println("ID         : " + rs.getInt("id"));
            System.out.println("Name       : " + rs.getString("name"));
            System.out.println("CGPA       : " + rs.getDouble("cgpa"));
        }

        rs.close();
        st.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void sortByName() {

    String query = "SELECT * FROM Student ORDER BY name ASC";

    try {

        Connection con = DatabaseConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        System.out.println("\n===== STUDENTS SORTED BY NAME =====");

        while (rs.next()) {

            System.out.println("------------------------------------");
            System.out.println("ID         : " + rs.getInt("id"));
            System.out.println("Name       : " + rs.getString("name"));
            System.out.println("Age        : " + rs.getInt("age"));
            System.out.println("Gender     : " + rs.getString("gender"));
            System.out.println("Department : " + rs.getString("department"));
            System.out.println("Email      : " + rs.getString("email"));
            System.out.println("Phone      : " + rs.getString("phone"));
            System.out.println("CGPA       : " + rs.getDouble("cgpa"));
        }

        rs.close();
        st.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void showDashboard() {

    String query = """
            SELECT
            COUNT(*) AS totalStudents,
            MAX(cgpa) AS highestCgpa,
            MIN(cgpa) AS lowestCgpa,
            AVG(cgpa) AS averageCgpa
            FROM Student
            """;

    try {

        Connection con = DatabaseConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {

            System.out.println("\n====================================");
            System.out.println("       STUDENT DASHBOARD");
            System.out.println("====================================");

            System.out.println("Total Students : " + rs.getInt("totalStudents"));
            System.out.println("Highest CGPA   : " + rs.getDouble("highestCgpa"));
            System.out.println("Lowest CGPA    : " + rs.getDouble("lowestCgpa"));
            System.out.printf("Average CGPA   : %.2f%n", rs.getDouble("averageCgpa"));

            System.out.println("====================================");
        }

        rs.close();
        st.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void searchStudentByName(String name) {

    String query = "SELECT * FROM Student WHERE name LIKE ?";

    try {

        Connection con = DatabaseConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, "%" + name + "%");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("--------------------------------");
            System.out.println("ID         : " + rs.getInt("id"));
            System.out.println("Name       : " + rs.getString("name"));
            System.out.println("Age        : " + rs.getInt("age"));
            System.out.println("Gender     : " + rs.getString("gender"));
            System.out.println("Department : " + rs.getString("department"));
            System.out.println("Email      : " + rs.getString("email"));
            System.out.println("Phone      : " + rs.getString("phone"));
            System.out.println("CGPA       : " + rs.getDouble("cgpa"));
            System.out.println("--------------------------------");
        }

        if (!found) {
            System.out.println("No Student Found!");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    // ================= DELETE STUDENT =================

public void deleteStudent(int id) {

    String query = "DELETE FROM Student WHERE id = ?";

    try {

        Connection con = DatabaseConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("✅ Student Deleted Successfully!");
        } else {
            System.out.println("❌ Student Not Found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    // ================= UPDATE STUDENT =================

public void updateStudent(Student student) {

    String query = "UPDATE Student SET name=?, age=?, gender=?, department=?, email=?, phone=?, cgpa=? WHERE id=?";

    try {

        Connection con = DatabaseConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, student.getName());
        ps.setInt(2, student.getAge());
        ps.setString(3, student.getGender());
        ps.setString(4, student.getDepartment());
        ps.setString(5, student.getEmail());
        ps.setString(6, student.getPhone());
        ps.setDouble(7, student.getCgpa());
        ps.setInt(8, student.getId());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("✅ Student Updated Successfully!");
        } else {
            System.out.println("❌ Student Not Found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    // ================= SEARCH STUDENT =================

public void searchStudentById(int id) {

    String query = "SELECT * FROM Student WHERE id = ?";

    try {

        Connection con = DatabaseConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n===== STUDENT FOUND =====");

            System.out.println("ID         : " + rs.getInt("id"));
            System.out.println("Name       : " + rs.getString("name"));
            System.out.println("Age        : " + rs.getInt("age"));
            System.out.println("Gender     : " + rs.getString("gender"));
            System.out.println("Department : " + rs.getString("department"));
            System.out.println("Email      : " + rs.getString("email"));
            System.out.println("Phone      : " + rs.getString("phone"));
            System.out.println("CGPA       : " + rs.getDouble("cgpa"));

        } else {

            System.out.println("❌ Student Not Found!");

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    // ================= ADD STUDENT =================

    public void addStudent(Student student) {

        String query = "INSERT INTO Student(id, name, age, gender, department, email, phone, cgpa) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getGender());
            ps.setString(5, student.getDepartment());
            ps.setString(6, student.getEmail());
            ps.setString(7, student.getPhone());
            ps.setDouble(8, student.getCgpa());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student Added Successfully!");
            } else {
                System.out.println("❌ Failed to Add Student!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW ALL STUDENTS =================

    public void viewAllStudents() {

        String query = "SELECT * FROM Student";

        try {

            Connection con = DatabaseConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n========== STUDENT LIST ==========\n");

            while (rs.next()) {

                System.out.println("ID         : " + rs.getInt("id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Age        : " + rs.getInt("age"));
                System.out.println("Gender     : " + rs.getString("gender"));
                System.out.println("Department : " + rs.getString("department"));
                System.out.println("Email      : " + rs.getString("email"));
                System.out.println("Phone      : " + rs.getString("phone"));
                System.out.println("CGPA       : " + rs.getDouble("cgpa"));

                System.out.println("-----------------------------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}