package com.cambridge.jdbccrud;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // CREATE
        dao.addStudent(2, "Shashank", "shashank@gmail.com");

        // READ
        System.out.println("Get By ID:");
        dao.getStudentById(1);

        System.out.println("\nAll Students:");
        dao.getAllStudents();

        // UPDATE
        dao.updateStudentEmail(1, "updated@gmail.com");

        // DELETE
        dao.deleteStudent(1);
    }
}
