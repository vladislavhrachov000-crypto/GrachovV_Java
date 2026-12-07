package ua.university.controller;

import ua.university.model.Subdivision;

/**
 * Спільна поведінка створювачів підрозділів: генерація назви та створення голови.
 */
public abstract class UnitCreator<T extends Subdivision> implements Creator<T> {

    private final String namePrefix;
    private int counter = 0;
    protected final HumanCreator headCreator;

    protected UnitCreator(String namePrefix, HumanCreator headCreator) {
        this.namePrefix = namePrefix;
        this.headCreator = headCreator;
    }

    protected String nextName() {
        return namePrefix + " №" + (++counter);
    }
}
