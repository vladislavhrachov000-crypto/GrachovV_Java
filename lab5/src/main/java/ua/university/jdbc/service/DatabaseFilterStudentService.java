package ua.university.jdbc.service;

import ua.university.jdbc.dao.StudentDao;
import ua.university.jdbc.model.Student;

import java.util.List;

/**
 * Принцип 2: SQL-запит формується під запит користувача,
 * а відбір студентів за місяцем виконує сервер бази даних.
 */
public class DatabaseFilterStudentService implements StudentService {

    private final StudentDao studentDao;

    public DatabaseFilterStudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public String getDescription() {
        return "відбір виконує сервер бази даних (SQL WHERE)";
    }

    @Override
    public List<Student> findByBirthMonth(int month) {
        return studentDao.findByBirthMonth(month);
    }
}
