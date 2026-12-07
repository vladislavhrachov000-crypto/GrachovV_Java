package ua.university.jdbc;

import ua.university.jdbc.dao.JdbcStudentDao;
import ua.university.jdbc.dao.StudentDao;
import ua.university.jdbc.db.ConnectionFactory;
import ua.university.jdbc.db.DataAccessException;
import ua.university.jdbc.model.Student;
import ua.university.jdbc.service.DatabaseFilterStudentService;
import ua.university.jdbc.service.JavaFilterStudentService;
import ua.university.jdbc.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Run {

    private static final String[] MONTHS_LOCATIVE = {
            "січні", "лютому", "березні", "квітні", "травні", "червні",
            "липні", "серпні", "вересні", "жовтні", "листопаді", "грудні"};

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        StudentDao studentDao = new JdbcStudentDao(new ConnectionFactory());
        StudentService databaseService = new DatabaseFilterStudentService(studentDao);
        StudentService javaService = new JavaFilterStudentService(studentDao);

        while (true) {
            int month = readInt("Введіть номер місяця (1-12, 0 - вихід): ", 0, 12);
            if (month == 0) {
                System.out.println("Роботу завершено.");
                return;
            }
            int approach = readInt("Принцип пошуку (1 - відбір у Java, 2 - SQL-запит на сервері): ", 1, 2);
            StudentService service = (approach == 1) ? javaService : databaseService;

            try {
                printStudents(month, service);
            } catch (DataAccessException e) {
                System.out.println("Помилка роботи з базою даних: " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("Причина: " + e.getCause().getMessage());
                }
            }
            System.out.println();
        }
    }

    private static void printStudents(int month, StudentService service) {
        List<Student> students = service.findByBirthMonth(month);
        System.out.println("Метод: " + service.getDescription());
        if (students.isEmpty()) {
            System.out.println("Студентів, які народилися у " + MONTHS_LOCATIVE[month - 1] + ", немає.");
            return;
        }
        System.out.println("Студенти, які народилися у " + MONTHS_LOCATIVE[month - 1]
                + " (" + students.size() + "):");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (SCANNER.hasNextInt()) {
                int value = SCANNER.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Число повинно бути в діапазоні від " + min + " до " + max + ".");
            } else {
                System.out.println("Потрібно ввести ціле число.");
                SCANNER.next();
            }
        }
    }
}
