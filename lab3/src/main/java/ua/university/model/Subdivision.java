package ua.university.model;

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
}
