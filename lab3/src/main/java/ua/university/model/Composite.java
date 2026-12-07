package ua.university.model;

import java.util.List;

/**
 * Підрозділ, який складається з підрозділів (або людей) нижчого рівня.
 */
public interface Composite<T> {

    List<T> getChildren();

    void add(T child);
}
