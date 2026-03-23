package Session3.Lession1.Model;

import java.util.Scanner;

public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String department;

    public Patient() {
    }

    public Patient(int patientId, String name, int age, String department) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.department = department;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }


    public void displayInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }

    public void InputData() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tên bệnh nhân: ");
        this.name = scanner.nextLine().replaceAll("'", "");

        System.out.print("Nhập tuổi bệnh nhân: ");
        this.age = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập khoa điều trị: ");
        this.department = scanner.nextLine();
    }
}