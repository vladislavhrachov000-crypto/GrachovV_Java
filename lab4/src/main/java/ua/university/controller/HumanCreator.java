package ua.university.controller;

import ua.university.model.Human;
import ua.university.model.Sex;

/**
 * Найнижчий рівень створювачів: створює людей з різними ім'ям, прізвищем, по батькові та статтю.
 */
public class HumanCreator implements Creator<Human> {

    private static final String[] MALE_NAMES = {
            "Олександр", "Андрій", "Дмитро", "Максим", "Іван", "Богдан", "Тарас", "Олег", "Юрій", "Назар"};
    private static final String[] MALE_PATRONYMICS = {
            "Олексійович", "Миколайович", "Петрович", "Іванович", "Сергійович", "Андрійович", "Володимирович",
            "Васильович", "Михайлович", "Богданович"};
    private static final String[] FEMALE_NAMES = {
            "Олена", "Марія", "Анна", "Наталія", "Ірина", "Оксана", "Софія", "Юлія", "Катерина", "Дарина"};
    private static final String[] FEMALE_PATRONYMICS = {
            "Олексіївна", "Миколаївна", "Петрівна", "Іванівна", "Сергіївна", "Андріївна", "Володимирівна",
            "Василівна", "Михайлівна", "Богданівна"};
    private static final String[] LAST_NAMES = {
            "Шевченко", "Коваленко", "Бондаренко", "Ткаченко", "Кравченко", "Мельник",
            "Мороз", "Лисенко", "Савченко", "Петренко", "Гончаренко", "Руденко"};

    private int counter = 0;

    @Override
    public Human create() {
        int i = counter++;
        int k = i / 2;
        boolean male = i % 2 == 0;

        String lastName = LAST_NAMES[(i * 7 + 3) % LAST_NAMES.length];
        String firstName = male
                ? MALE_NAMES[k % MALE_NAMES.length]
                : FEMALE_NAMES[k % FEMALE_NAMES.length];
        String patronymic = male
                ? MALE_PATRONYMICS[(k * 3 + 1) % MALE_PATRONYMICS.length]
                : FEMALE_PATRONYMICS[(k * 3 + 1) % FEMALE_PATRONYMICS.length];

        return new Human(firstName, lastName, patronymic, male ? Sex.MALE : Sex.FEMALE);
    }
}
