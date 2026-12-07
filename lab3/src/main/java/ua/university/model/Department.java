package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department extends Subdivision implements Composite<Group> {

    private List<Group> groups = new ArrayList<>();

    public Department(String name, Human head) {
        super(name, head);
    }

    @Override
    public List<Group> getChildren() {
        return Collections.unmodifiableList(groups);
    }

    @Override
    public void add(Group child) {
        groups.add(child);
    }
}
