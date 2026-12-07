package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Group that = (Group) o;
        return students.equals(that.students);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), students);
    }
}
