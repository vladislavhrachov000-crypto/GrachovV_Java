package ua.university;

import ua.university.controller.DepartmentCreator;
import ua.university.controller.FacultyCreator;
import ua.university.controller.GroupCreator;
import ua.university.controller.HumanCreator;
import ua.university.controller.StudentCreator;
import ua.university.controller.UniversityCreator;
import ua.university.model.Department;
import ua.university.model.Faculty;
import ua.university.model.Group;
import ua.university.model.Student;
import ua.university.model.University;

public class Run {

    public static void main(String[] args) {
        University university = createTypycalUniversity();
        printUniversity(university);
    }

    /**
     * Створює типовий університет: 2 факультети, на кожному 2 кафедри,
     * на кожній кафедрі 2 групи, в кожній групі 3 студенти.
     */
    public static University createTypycalUniversity() {
        HumanCreator humanCreator = new HumanCreator();
        StudentCreator studentCreator = new StudentCreator(humanCreator);
        GroupCreator groupCreator = new GroupCreator(humanCreator, studentCreator, 3);
        DepartmentCreator departmentCreator = new DepartmentCreator(humanCreator, groupCreator, 2);
        FacultyCreator facultyCreator = new FacultyCreator(humanCreator, departmentCreator, 2);
        UniversityCreator universityCreator = new UniversityCreator(humanCreator, facultyCreator, 2);
        return universityCreator.create();
    }

    private static void printUniversity(University university) {
        System.out.println(university);
        for (Faculty faculty : university.getChildren()) {
            System.out.println("  " + faculty);
            for (Department department : faculty.getChildren()) {
                System.out.println("    " + department);
                for (Group group : department.getChildren()) {
                    System.out.println("      " + group);
                    for (Student student : group.getChildren()) {
                        System.out.println("        Студент: " + student);
                    }
                }
            }
        }
    }
}
