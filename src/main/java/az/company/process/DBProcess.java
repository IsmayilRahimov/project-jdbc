package az.company.process;

import az.company.connection.DBConnection;
import az.company.entity.Student;

import java.sql.*;
import java.util.Scanner;

public class DBProcess {

    private static Connection connection = DBConnection.getConnection();
    private static PreparedStatement preparedStatement = null;
    private static ResultSet resultSet = null;

    public static void createStudentTable() {
        try {
            String query = "CREATE TABLE student(studentId  INT PRIMARY KEY NOT NULL, name VARCHAR(255)," + " surname VARCHAR(255)," + " birthdate INT, studentNumber VARCHAR(30))";
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.execute();
            System.out.println("Student Table has created successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        DBConnection.closeConnection();

    }

    public static void insertStudent(Student student) {
        try {
            String query = "INSERT INTO student (studentId , name, surname , birthdate , studentNumber ) VALUES (?,?,?,?,?)";
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, student.getId());
            preparedStatement.setString(2, student.getName());
            preparedStatement.setString(3, student.getSurname());
            preparedStatement.setInt(4, student.getBirtOfDate());
            preparedStatement.setString(5, student.getStudentNumber());

            preparedStatement.execute();
            System.out.println("Data inserted successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void updateStudent() {
        String query = "UPDATE student SET name = ?, surname = ?, birthdate = ?, studentNumber = ? WHERE studentId = ?";

        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "Ali");
            preparedStatement.setString(2, "Aliyev");
            preparedStatement.setInt(3, 2005);
            preparedStatement.setString(4, "3219904124");
            preparedStatement.setInt(5, 1);
            preparedStatement.executeUpdate();
            System.out.println("Data updated successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBConnection.closeConnection();
        }

    }

    public static void deleteStudent() {
        String query = "DELETE FROM student WHERE studentId = ?";

        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, 1);
            preparedStatement.executeUpdate();
            System.out.println("Data deleted successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBConnection.closeConnection();
        }
    }

    public static void findStudentById() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter student Id: ");
        int studentId = scanner.nextInt();

        String query = "SELECT * FROM student WHERE studentId = ?";
        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, studentId);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Integer id = resultSet.getInt(1);
                String name = resultSet.getString(2);
                String surname = resultSet.getString(3);
                Integer birtOfDate = resultSet.getInt(4);
                String studentNumber = resultSet.getString(5);
                System.out.println("Student Id: " + id + " Name: " + name + " Surname: " + surname + " Birthdate: " + birtOfDate + " StudentNumber: " + studentNumber);
            }
//            System.out.println("Data fetched successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBConnection.closeConnection();
        }

    }

    public static void findStudentLikeName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a litter letter : ");
        String letter = scanner.next();

        String query = "SELECT * FROM student WHERE name LIKE  '" + letter + "%'  ";
        try {
            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String name = resultSet.getString(2);
                String surname = resultSet.getString(3);
                System.out.println(name + " " + surname);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


}
