package ua.university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        University that = (University) o;
        return faculties.equals(that.faculties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), faculties);
    }
}
