package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Group extends Subdivision implements Composite<Student> {

    private List<Student> students = new ArrayList<>();

    public Group(String name, Human head) {
        super(name, head);
    }

    @Override
    public List<Student> getChildren() {
        return Collections.unmodifiableList(students);
    }

    @Override
    public void add(Student child) {
        students.add(child);
    }
}
