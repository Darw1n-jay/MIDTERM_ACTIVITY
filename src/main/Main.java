package main;

import config.config;
import java.util.Scanner;

public class Main {

    public static void addStudents() {
        Scanner sc = new Scanner(System.in);
        config conf = new config();

        System.out.print("Student First Name: ");
        String fname = sc.nextLine();

        System.out.print("Student Last Name: ");
        String lname = sc.nextLine();

        System.out.print("Student Email: ");
        String email = sc.nextLine();

        System.out.print("Student Status: ");
        String status = sc.nextLine();

        String sql = "INSERT INTO Student (s_fname, s_lname, s_email, s_status) VALUES (?, ?, ?, ?)";

        conf.addRecord(sql, fname, lname, email, status);
    }

    public static void main(String[] args) {
        config conf = new config();
        conf.connectDB();  // Just to test the connection
        addStudents();     // Add a student
    }
    

}
