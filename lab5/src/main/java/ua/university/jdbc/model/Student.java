package ua.university.jdbc.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Student {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final int id;
    private final String lastName;
    private final String firstName;
    private final String patronymic;
    private final LocalDate birthDate;
    private final String recordBookNumber;

    public Student(int id, String lastName, String firstName, String patronymic,
                   LocalDate birthDate, String recordBookNumber) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
        this.birthDate = birthDate;
        this.recordBookNumber = recordBookNumber;
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getRecordBookNumber() {
        return recordBookNumber;
    }

    @Override
    public String toString() {
        return String.format("%-3d %-12s %-10s %-14s %s  %s",
                id, lastName, firstName, patronymic, birthDate.format(DATE_FORMAT), recordBookNumber);
    }
}
