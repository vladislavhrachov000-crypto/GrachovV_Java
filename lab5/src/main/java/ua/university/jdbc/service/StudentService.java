package ua.university.jdbc.service;

import ua.university.jdbc.model.Student;

import java.util.List;

public interface StudentService {

    String getDescription();

    List<Student> findByBirthMonth(int month);
}
