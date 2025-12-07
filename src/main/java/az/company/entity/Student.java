package az.company.entity;

public class Student {
    private Integer id;
    private String name;
    private String surname;
    private Integer birtOfDate;
    private String studentNumber;


    public Student(Integer id, String name, String surname, Integer birtOfDate, String studentNumber) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.birtOfDate = birtOfDate;
        this.studentNumber = studentNumber;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Integer getBirtOfDate() {
        return birtOfDate;
    }

    public void setBirtOfDate(Integer birtOfDate) {
        this.birtOfDate = birtOfDate;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }
}
