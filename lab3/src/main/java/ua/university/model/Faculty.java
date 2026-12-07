package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
}
