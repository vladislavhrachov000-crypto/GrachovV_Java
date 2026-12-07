package ua.university.jdbc.dao;

import ua.university.jdbc.model.Student;

import java.util.List;

public interface StudentDao {

    /** Повертає всіх студентів з бази даних. */
    List<Student> findAll();

    /** Повертає студентів, які народилися у вказаному місяці (1..12) - відбір виконує СУБД. */
    List<Student> findByBirthMonth(int month);
}
