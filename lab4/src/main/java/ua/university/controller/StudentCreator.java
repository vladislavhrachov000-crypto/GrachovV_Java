package ua.university.controller;

import ua.university.model.Human;
import ua.university.model.Student;

public class StudentCreator implements Creator<Student> {

    private final HumanCreator humanCreator;

    public StudentCreator(HumanCreator humanCreator) {
        this.humanCreator = humanCreator;
    }

    @Override
    public Student create() {
        Human human = humanCreator.create();
        return new Student(human.getFirstName(), human.getLastName(), human.getPatronymic(), human.getSex());
    }
}
