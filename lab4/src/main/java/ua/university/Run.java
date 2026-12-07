package ua.university;

import ua.university.controller.DepartmentCreator;
import ua.university.controller.FacultyCreator;
import ua.university.controller.GroupCreator;
import ua.university.controller.HumanCreator;
import ua.university.controller.JsonManager;
import ua.university.controller.StudentCreator;
import ua.university.controller.UniversityCreator;
import ua.university.model.University;

import java.io.IOException;
import java.nio.file.Path;

public class Run {

    public static void main(String[] args) throws IOException {
        JsonManager jsonManager = new JsonManager();
        Path file = Path.of("university.json");

        University oldUniversity = createTypycalUniversity();
        jsonManager.writeToFile(oldUniversity, file);
        System.out.println("Університет записано у файл: " + file.toAbsolutePath());

        University newUniversity = jsonManager.readFromFile(file);
        System.out.println("Університет зчитано з файлу: " + newUniversity);
        System.out.println("oldUniversity.equals(newUniversity) = " + oldUniversity.equals(newUniversity));
    }

    /**
     * Створює типовий університет: у кожному підрозділі по два підрозділи нижчого рівня
     * (2 факультети, на кожному 2 кафедри, на кожній 2 групи, в кожній групі 2 студенти).
     */
    public static University createTypycalUniversity() {
        HumanCreator humanCreator = new HumanCreator();
        StudentCreator studentCreator = new StudentCreator(humanCreator);
        GroupCreator groupCreator = new GroupCreator(humanCreator, studentCreator, 2);
        DepartmentCreator departmentCreator = new DepartmentCreator(humanCreator, groupCreator, 2);
        FacultyCreator facultyCreator = new FacultyCreator(humanCreator, departmentCreator, 2);
        UniversityCreator universityCreator = new UniversityCreator(humanCreator, facultyCreator, 2);
        return universityCreator.create();
    }
}
