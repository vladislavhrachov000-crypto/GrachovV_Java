package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Faculty extends Subdivision implements Composite<Department> {

    private List<Department> departments = new ArrayList<>();

    public Faculty(String name, Human head) {
        super(name, head);
    }

    @Override
    public List<Department> getChildren() {
        return Collections.unmodifiableList(departments);
    }

    @Override
    public void add(Department child) {
        departments.add(child);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Faculty that = (Faculty) o;
        return departments.equals(that.departments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), departments);
    }
}
