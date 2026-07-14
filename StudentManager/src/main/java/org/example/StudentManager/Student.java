package org.example.StudentManager;
import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "students_gen")
    @SequenceGenerator(name = "students_gen", sequenceName = "STUDENTS_SEQ", allocationSize = 1)
    private int id;
    private String name;
    private String email;
    private String course;
    public Student() {}
    public Student(int id, String name, String email, String course){
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getCourse() {
        return course;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setCourse(String course) {
        this.course = course;
    }
}

