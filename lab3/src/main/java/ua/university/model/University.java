package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class University extends Subdivision implements Composite<Faculty> {

    private List<Faculty> faculties = new ArrayList<>();

    public University(String name, Human head) {
        super(name, head);
    }

    @Override
    public List<Faculty> getChildren() {
        return Collections.unmodifiableList(faculties);
    }

    @Override
    public void add(Faculty child) {
        faculties.add(child);
    }
}
