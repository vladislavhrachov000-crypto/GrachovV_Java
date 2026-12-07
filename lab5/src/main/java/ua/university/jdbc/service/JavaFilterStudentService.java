package ua.university.jdbc.service;

import ua.university.jdbc.dao.StudentDao;
import ua.university.jdbc.model.Student;

import java.util.List;

/**
 * Принцип 1: з бази даних завжди забирається весь перелік студентів,
 * а пошук потрібних виконується на стороні Java.
 */
public class JavaFilterStudentService implements StudentService {

    private final StudentDao studentDao;

    public JavaFilterStudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public String getDescription() {
        return "завантажено всіх студентів, відбір виконує Java";
    }

    @Override
    public List<Student> findByBirthMonth(int month) {
        return studentDao.findAll().stream()
                .filter(student -> student.getBirthDate().getMonthValue() == month)
                .toList();
    }
}
