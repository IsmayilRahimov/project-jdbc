package az.company;


import az.company.entity.Student;
import az.company.process.DBProcess;


public class Main {
    public static void main(String[] args) {
//        DBProcess.updateStudent();
//        Student student = new Student(2, "Veli", "Quliyev", 2005, "555");
//
//        DBProcess.insertStudent(student);
//        DBProcess.createStudentTable();
//        DBProcess.deleteStudent();
//        DBProcess.findStudentById();
        DBProcess.findStudentLikeName();


    }
}