package ua.university.model;

import java.util.Objects;

/**
 * Базовий клас для всіх структурних підрозділів університету.
 * Кожен підрозділ має назву та голову типу Human.
 */
public abstract class Subdivision {

    private String name;
    private Human head;

    protected Subdivision(String name, Human head) {
        this.name = name;
        this.head = head;
    }

    public String getName() {
        return name;
    }

    public Human getHead() {
        return head;
    }

    @Override
    public String toString() {
        return name + ", голова: " + head;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Subdivision that = (Subdivision) o;
        return Objects.equals(name, that.name) && Objects.equals(head, that.head);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, head);
    }
}
