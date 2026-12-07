package ua.university.jdbc.dao;

import ua.university.jdbc.db.ConnectionFactory;
import ua.university.jdbc.db.DataAccessException;
import ua.university.jdbc.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcStudentDao implements StudentDao {

    private static final String SELECT_ALL =
            "SELECT id, last_name, first_name, patronymic, birth_date, record_book_number "
                    + "FROM students ORDER BY last_name, first_name";

    private static final String SELECT_BY_MONTH =
            "SELECT id, last_name, first_name, patronymic, birth_date, record_book_number "
                    + "FROM students WHERE EXTRACT(MONTH FROM birth_date) = ? "
                    + "ORDER BY last_name, first_name";

    private final ConnectionFactory connectionFactory;

    public JdbcStudentDao(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public List<Student> findAll() {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            return mapStudents(resultSet);
        } catch (SQLException e) {
            throw new DataAccessException("Помилка при отриманні списку студентів", e);
        }
    }

    @Override
    public List<Student> findByBirthMonth(int month) {
        try (Connection connection = connectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_MONTH)) {
            statement.setInt(1, month);
            try (ResultSet resultSet = statement.executeQuery()) {
                return mapStudents(resultSet);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Помилка при пошуку студентів за місяцем народження", e);
        }
    }

    private List<Student> mapStudents(ResultSet resultSet) throws SQLException {
        List<Student> students = new ArrayList<>();
        while (resultSet.next()) {
            students.add(new Student(
                    resultSet.getInt("id"),
                    resultSet.getString("last_name"),
                    resultSet.getString("first_name"),
                    resultSet.getString("patronymic"),
                    resultSet.getDate("birth_date").toLocalDate(),
                    resultSet.getString("record_book_number")));
        }
        return students;
    }
}
