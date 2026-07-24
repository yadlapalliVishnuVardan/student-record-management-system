package model;

public class Student {

    // Attributes
    private int id;
    private String name;
    private int age;
    private String gender;
    private String department;
    private String email;
    private String phone;
    private double cgpa;

    // Constructor
    public Student(int id, String name, int age, String gender,
                   String department, String email, String phone, double cgpa) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.email = email;
        this.phone = phone;
        this.cgpa = cgpa;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public double getCgpa() {
        return cgpa;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    // Display Method
    public void displayStudent() {

        System.out.println("--------------- Student Details ---------------");
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Gender     : " + gender);
        System.out.println("Department : " + department);
        System.out.println("Email      : " + email);
        System.out.println("Phone      : " + phone);
        System.out.println("CGPA       : " + cgpa);
        System.out.println("-----------------------------------------------");
    }
}